"""Export IGNY's RuleFactory declarations for carpet-rules-database."""
import json
import re
import sys
from pathlib import Path

# Keep the paths expected by the database independent of the source layout.
OUTPUT_SETTINGS = Path("src/main/java/com/liuyue/igny/IGNYSettings.java")
OUTPUT_LANG = Path("src/main/resources/assets/carpet-igny-addition/lang/en_us.json")
OUTPUT_MANIFEST = Path(".carpet-rules-files")
STRING = r'"(?:\\.|[^"\\])*"'
QUOTED = rf"""{STRING}|'(?:\\.|[^'\\])*'"""
INTEGER = r"-?(?:0|[1-9](?:_?[0-9])*)"
DIGITS = r"[0-9](?:_?[0-9])*"
DECIMAL = rf"-?{DIGITS}(?:\.{DIGITS})?(?:[eE][+-]?{DIGITS})?[fFdD]?"


def strip_comments(source):
    # Unwrap both preprocessor forms outside literals, keeping source line numbers.
    def replace(match):
        if match[0].startswith(('"', "'")):
            return match[0]
        return " " + "\n" * match[0].count("\n")

    return re.sub(rf"{QUOTED}|^[ \t]*//\$\$|/\*\$\$|\$\$\*/|//[^\n]*|/\*.*?\*/",
                  replace, source, flags=re.S | re.M)


def closing_paren(source, start):
    depth = 1
    for token in re.compile(rf"{QUOTED}|[()]").finditer(source, start):
        if token[0] == '(':
            depth += 1
        elif token[0] == ')':
            depth -= 1
            if depth == 0:
                return token.start()
    raise ValueError("unclosed call")


def calls(chain):
    """Consume the whole chain, including nested validator and listener calls."""
    pos = 0
    while True:
        match = re.compile(r'\s*\.\s*(\w+)\s*\(').match(chain, pos)
        if not match:
            raise ValueError(f"expected builder call near {chain[pos:pos+60]!r}")
        start = match.end()
        end = closing_paren(chain, start)
        pos = end + 1
        args = chain[start:end].strip()
        if match[1] == "build" and not args:
            if not re.match(r'\s*\)\s*;', chain[pos:]):
                raise ValueError("expected end of registration")
            return
        yield match[1], args


def default_value(value, types):
    if value in ("true", "false"):
        return "boolean", value, ["true", "false"]
    # Keep Java type suffixes so exported numeric fields remain valid Java.
    if re.fullmatch(INTEGER + r"[Ll]?", value):
        kind = "long" if value[-1] in "Ll" else "int"
        return kind, value.replace("_", ""), []
    if re.fullmatch(DECIMAL, value) and re.search(r"[.eEfFdD]", value):
        kind = "float" if value[-1] in "Ff" else "double"
        return kind, value.replace("_", ""), []
    if re.fullmatch(STRING, value):
        return "String", value, []
    kind, _, constant = value.partition(".")
    if kind in types:
        members, options = types[kind]
        default = members.get(constant)
        if kind == "CommandPermissionLevel":
            call = re.fullmatch(rf"of\s*\(\s*({STRING})\s*\)", constant)
            if call:
                default = json.loads(call[1]).lower()
        if default in options:
            return "String", json.dumps(default), options.copy()
    raise ValueError(f"unsupported default {value!r}")


def arguments(args, constants=None):
    # Only accept literal arguments or known category constants, never expressions.
    token = rf'{STRING}|[^,"\s]+'
    if not re.fullmatch(rf'(?:{token})(?:\s*,\s*(?:{token}))*', args):
        raise ValueError(f"invalid arguments {args!r}")
    for item in re.findall(token, args):
        if re.fullmatch(STRING, item):
            yield json.loads(item)
        elif constants is not None and re.fullmatch(r"(?:(?:IGNYRuleCategory|RuleCategory)\.)?\w+", item):
            yield constants[item.split(".")[-1]]
        elif constants is None and re.fullmatch(INTEGER, item):
            yield str(int(item))
        else:
            raise ValueError(f"unsupported argument {item!r}")


def render(name, value, chain, constants, types):
    kind, literal, options = default_value(value, types)
    categories = [constants["IGNY"]]
    strict = True
    for method, args in calls(chain):
        if method == "addCategories":
            categories.extend(arguments(args, constants))
        elif method == "addOptions":
            options.extend(arguments(args))
        elif method in ("setCommand", "setClient") and not args:
            categories.append(method[3:].lower())
        elif method == "setLenient" and not args:
            strict = False
        elif method not in ("addListener", "addValidator", "addSilenceValidator"):
            raise ValueError(f"unsupported builder method {method}")

    def array(items):
        return "{" + ", ".join(map(json.dumps, dict.fromkeys(items))) + "}"

    # The database defaults to true but misreads explicit strict = true.
    attrs = [f"categories = {array(categories)}"]
    if not strict or not options:
        attrs.append("strict = false")
    if options:
        attrs.append(f"options = {array(options)}")
    return (f"    @Rule({', '.join(attrs)})\n"
            f"    public static {kind} {name} = {literal};\n")


def convert(source, constants, settings_path="IGNYSettings.java", types=None):
    source = strip_comments(source)
    # Ignore registration-like text inside literals without shifting offsets.
    code = re.sub(QUOTED, lambda m: " " * len(m[0]), source)
    registrations = re.finditer(r'\bRuleAccessor\s*<[^>]+>\s+\w+\s*=\s*', code)
    fields = {}
    for match in registrations:
        line = source.count("\n", 0, match.start()) + 1
        factory = re.compile(
            r'register\s*\(\s*RuleFactory\s*\.\s*of\s*\(\s*"([A-Za-z_]\w*)"\s*,\s*'
        ).match(source, match.end())
        if not factory:
            raise ValueError(f"{settings_path}:{line}: unsupported registration")
        name = factory[1]
        try:
            if name in fields:
                raise ValueError("duplicate ID")
            end = closing_paren(source, factory.end())
            value = source[factory.end():end].strip()
            fields[name] = render(name, value, source[end + 1:], constants, types or {})
        except (KeyError, ValueError) as exc:
            raise ValueError(f"{settings_path}:{line}: {name}: {exc}") from exc

    if not fields or len(fields) != len(re.findall(r'\bRuleFactory\s*\.\s*of\s*\(', code)):
        raise ValueError("unmatched RuleFactory calls or no rules found")
    output = ("// Generated for carpet-rules-database. Do not edit.\n"
              "import carpet.api.settings.Rule;\n\n"
              "public class IGNYSettings {\n" + "\n".join(fields.values()) + "}\n")
    if re.findall(r'public static \w+ (\w+) =', output) != list(fields):
        raise ValueError("exported rule IDs differ from source")
    return output, fields.keys()


def find_unique_file(root, pattern):
    matches = sorted(path for path in root.rglob(pattern) if path.is_file())
    if len(matches) != 1:
        paths = ", ".join(map(str, matches))
        raise ValueError(f"Expected one {root}/**/{pattern}, found {len(matches)}: {paths}")
    return matches[0]


def load_types(root):
    # RuleFactory suggests lowercase enum names, but permission levels are a
    # separate class with more allowed values than public constants.
    manager = find_unique_file(root, "LinkedContainerManager.java")
    factory = find_unique_file(root, "RuleFactory.java")
    permission = find_unique_file(root, "CommandPermissionLevel.java")
    enum = re.search(r"\benum\s+LinkedContainerSetting\s*\{([^{}]*)\}",
                     strip_comments(manager.read_text("utf8")))
    if not enum or not re.fullmatch(r"\s*\w+(?:\s*,\s*\w+)*\s*,?\s*;?\s*", enum[1]):
        raise ValueError(f"{manager}: unsupported LinkedContainerSetting enum")
    members = {name: name.lower() for name in re.findall(r"\w+", enum[1])}

    suggestions = re.search(
        r"\btype\s*==\s*CommandPermissionLevel\.class\s*\)\s*\{\s*"
        r"(?:this\.)?suggestions\s*=\s*List\.of\s*\(([^()]*)\)\s*;",
        strip_comments(factory.read_text("utf8")))
    if not suggestions:
        raise ValueError(f"{factory}: missing CommandPermissionLevel suggestions")
    options = json.loads(f"[{suggestions[1]}]")
    levels = dict(re.findall(r'CommandPermissionLevel\s+(\w+)\s*=\s*of\s*\(\s*"(\w+)"\s*\)',
                             strip_comments(permission.read_text("utf8"))))
    if not levels or not all(isinstance(v, str) for v in options) or not set(levels.values()) <= set(options):
        raise ValueError(f"{permission}: inconsistent permission levels in {factory}")
    return {
        "LinkedContainerSetting": (members, list(members.values())),
        "CommandPermissionLevel": (levels, options),
    }


def main(destination, source_root=Path("src")):
    settings = find_unique_file(source_root, "IGNYSettings.java")
    category = find_unique_file(source_root, "IGNYRuleCategory.java")
    language = find_unique_file(source_root, "lang/en_us.json")
    constants = dict(re.findall(r'String\s+(\w+)\s*=\s*"(\w+)"',
                                strip_comments(category.read_text("utf8"))))
    output, names = convert(settings.read_text("utf8"), constants, settings, load_types(source_root))
    # V2Parser replaces the rule ID with display text if a .name key is present.
    translations = json.loads(language.read_bytes())
    pattern = re.compile(r"carpet\.rule\.(\w+)\.(desc|additional|extra\..+)")
    entries = {key: value for key, value in translations.items()
               if (match := pattern.fullmatch(key)) and match[1] in names}
    for name in names:
        desc = entries.get(f"carpet.rule.{name}.desc")
        if not isinstance(desc, str) or not desc.strip():
            raise ValueError(f"{language}: missing description for {name}")
    lang = (json.dumps(entries, ensure_ascii=False, indent=2) + "\n").encode()
    outputs = [(OUTPUT_SETTINGS, output.encode()), (OUTPUT_LANG, lang)]
    manifest = "".join(f"{path}\n" for path in sorted(p.as_posix() for p, _ in outputs))
    for path, data in [*outputs, (OUTPUT_MANIFEST, manifest.encode())]:
        target = destination / path
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_bytes(data)
    print(f"Exported {len(names)} rules")


if __name__ == "__main__":
    main(Path(sys.argv[1]))
