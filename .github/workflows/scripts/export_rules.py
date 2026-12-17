"""Export IGNY's RuleFactory declarations for carpet-rules-database."""
import json
import re
import sys
from pathlib import Path

# Keep the paths expected by the database independent of the source layout.
OUTPUT_SETTINGS = Path("src/main/java/com/liuyue/igny/IGNYSettings.java")
OUTPUT_LANG = Path("src/main/resources/assets/carpet-igny-addition/lang/en_us.json")
STRING = r'"(?:\\.|[^"\\])*"'
ENUM_OPTIONS = {
    "CommandPermissionLevel": ["true", "false", "ops", "0", "1", "2", "3", "4"],
    "LinkedContainerSetting": ["false", "only_link", "true"],
}


def strip_comments(source):
    # Keep line numbers and quoted strings intact.
    return re.sub(rf'{STRING}|//[^\n]*|/\*.*?\*/',
                  lambda m: m[0] if m[0].startswith('"') else ' ' + '\n' * m[0].count('\n'),
                  source, flags=re.S)


def calls(chain):
    """Consume the whole chain, including nested validator and listener calls."""
    pos = 0
    while True:
        match = re.compile(r'\s*\.\s*(\w+)\s*\(').match(chain, pos)
        if not match:
            raise ValueError(f"expected builder call near {chain[pos:pos+60]!r}")
        start = match.end()
        depth = 1
        for token in re.compile(rf"{STRING}|'(?:\\.|[^'\\])'|[()]").finditer(chain, start):
            if token[0] == '(':
                depth += 1
            elif token[0] == ')':
                depth -= 1
                if depth == 0:
                    break
        if depth:
            raise ValueError("unclosed builder call")
        pos = token.end()
        args = chain[start:token.start()].strip()
        if match[1] == "build" and not args:
            if not re.match(r'\s*\)\s*;', chain[pos:]):
                raise ValueError("expected end of registration")
            return
        yield match[1], args


def default_value(value):
    if value in ("true", "false"):
        return "boolean", value, ["true", "false"]
    if re.fullmatch(r"-?\d+", value):
        return "int", value, []
    if re.fullmatch(STRING, value):
        return "String", value, []
    kind, _, constant = value.partition(".")
    if kind in ENUM_OPTIONS and constant.lower() in ENUM_OPTIONS[kind]:
        return "String", json.dumps(constant.lower()), ENUM_OPTIONS[kind].copy()
    raise ValueError(f"unsupported default {value!r}")


def render(name, value, chain, constants):
    kind, literal, options = default_value(value)
    categories = [constants["IGNY"]]
    strict = True
    for method, args in calls(chain):
        if method == "addCategories":
            categories.extend(constants[key.strip()] for key in args.split(","))
        elif method == "addOptions":
            items = json.loads(f"[{args}]")
            if not items or any(type(i) not in (str, int) for i in items):
                raise ValueError(f"invalid options {args}")
            options.extend(map(str, items))
        elif method in ("setCommand", "setClient") and not args:
            categories.append(method[3:].lower())
        elif method == "setLenient" and not args:
            strict = False
        elif method not in ("addListener", "addValidator"):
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


def convert(source, constants, settings_path="IGNYSettings.java"):
    # Include rules for every Minecraft version, even inactive preprocessor blocks.
    source = strip_comments(source.replace("/*$$", "").replace("$$*/", ""))
    registrations = list(re.finditer(r'\bRuleAccessor\s*<[^>]+>\s+\w+\s*=\s*', source))
    fields = {}
    for match in registrations:
        line = source.count("\n", 0, match.start()) + 1
        factory = re.compile(
            rf'register\s*\(\s*RuleFactory\s*\.\s*of\s*\(\s*"([A-Za-z_]\w*)"\s*,\s*({STRING}|[^)]+)\s*\)'
        ).match(source, match.end())
        if not factory:
            raise ValueError(f"{settings_path}:{line}: unsupported registration")
        name, value = factory.groups()
        try:
            if name in fields:
                raise ValueError("duplicate ID")
            fields[name] = render(name, value.strip(), source[factory.end():], constants)
        except (KeyError, ValueError) as exc:
            raise ValueError(f"{settings_path}:{line}: {name}: {exc}") from exc

    if not fields or len(fields) != len(re.findall(r'\bRuleFactory\s*\.\s*of\s*\(', source)):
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


def main(destination, source_root=Path("src")):
    settings = find_unique_file(source_root, "IGNYSettings.java")
    category = find_unique_file(source_root, "IGNYRuleCategory.java")
    language = find_unique_file(source_root, "lang/en_us.json")
    constants = dict(re.findall(r'String\s+(\w+)\s*=\s*"(\w+)"',
                                strip_comments(category.read_text("utf8"))))
    output, names = convert(settings.read_text("utf8"), constants, settings)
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
    for path, data in [(OUTPUT_SETTINGS, output.encode()), (OUTPUT_LANG, lang)]:
        target = destination / path
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_bytes(data)
    print(f"Exported {len(names)} rules")


if __name__ == "__main__":
    main(Path(sys.argv[1]))
