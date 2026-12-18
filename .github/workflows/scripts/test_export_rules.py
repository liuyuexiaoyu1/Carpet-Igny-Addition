import json
import unittest
from pathlib import Path
from tempfile import TemporaryDirectory

from export_rules import convert, load_types, main

RULE = '''public static final RuleAccessor<Boolean> TEST = register(
    RuleFactory.of("realId", false)
        .addCategories(FEATURE)
        .addListener((s, v) -> { update(v); })
        .build()
);'''
CATEGORIES = {"IGNY": "IGNY", "FEATURE": "feature"}
TYPE_INPUTS = {
    "moved/LinkedContainerManager.java": "enum LinkedContainerSetting { FALSE, ONLY_LINK, TRUE }",
    "rule/RuleFactory.java": '''if (this.type == CommandPermissionLevel.class) {
        this.suggestions = List.of("ops", "2", "3");
    }''',
    "rule/CommandPermissionLevel.java": 'public static final CommandPermissionLevel OPS = of("ops");',
}


def write_inputs(src, inputs):
    for name, content in inputs.items():
        path = src / name
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(content, encoding="utf8")


class ExportTests(unittest.TestCase):
    def test_moved_inputs_keep_database_paths(self):
        with TemporaryDirectory() as tmp:
            src = Path(tmp) / "src"
            out = Path(tmp) / "out"
            inputs = {
                "new/settings/IGNYSettings.java": RULE,
                "other/IGNYRuleCategory.java": 'String IGNY = "IGNY"; String FEATURE = "feature";',
                "assets/new_id/lang/en_us.json": json.dumps({
                    "carpet.rule.realId.desc": "Example",
                    "carpet.rule.realId.name": "Display name",
                    "carpet.rule.realId.extra.0": "Extra",
                    "carpet.rule.realId.additional": "Hint",
                    "carpet.rule.deleted.desc": "Old",
                    "carpet.rule.deleted.extra.0": "Old extra",
                }),
            }
            write_inputs(src, {**TYPE_INPUTS, **inputs})
            main(out, src)
            java = out / "src/main/java/com/liuyue/igny/IGNYSettings.java"
            lang = out / "src/main/resources/assets/carpet-igny-addition/lang/en_us.json"
            manifest = out / ".carpet-rules-files"
            self.assertNotIn("package ", java.read_text("utf8"))
            self.assertEqual(manifest.read_text("utf8").splitlines(), [
                "src/main/java/com/liuyue/igny/IGNYSettings.java",
                "src/main/resources/assets/carpet-igny-addition/lang/en_us.json",
            ])
            self.assertEqual(json.loads(lang.read_bytes()), {
                "carpet.rule.realId.desc": "Example",
                "carpet.rule.realId.extra.0": "Extra",
                "carpet.rule.realId.additional": "Hint",
            })
            (src / "assets/new_id/lang/en_us.json").write_text("{}", encoding="utf8")
            with self.assertRaisesRegex(ValueError, "missing description for realId"):
                main(out / "failed", src)
            self.assertFalse((out / "failed").exists())

    def test_missing_or_ambiguous_input_stops_export(self):
        with TemporaryDirectory() as tmp:
            src = Path(tmp) / "src"
            out = Path(tmp) / "out"
            with self.assertRaisesRegex(ValueError, "IGNYSettings.java, found 0"):
                main(out, src)
            for folder in ("first", "second"):
                (src / folder).mkdir(parents=True)
                (src / folder / "IGNYSettings.java").touch()
            with self.assertRaisesRegex(ValueError, "IGNYSettings.java, found 2"):
                main(out, src)
            self.assertFalse(out.exists())

    def test_version_blocks_and_comments(self):
        source = f"// RuleFactory.of(...)\n/* {RULE} */\n/*$$ {RULE} $$*/"
        output, names = convert(source, CATEGORIES)
        self.assertEqual(list(names), ["realId"])
        self.assertEqual(output.count("@Rule("), 1)
        self.assertIn('categories = {"IGNY", "feature"}', output)
        self.assertIn("public static boolean realId = false;", output)
        self.assertNotIn("strict =", output)

    def test_options_and_flags(self):
        source = RULE.replace("Boolean", "String").replace("false", '"a,b"').replace(
            ".build()", '.addOptions("a,b", "c").setClient().setLenient().build()')
        output, _ = convert(source, CATEGORIES)
        self.assertIn('options = {"a,b", "c"}', output)
        self.assertIn('"client"', output)
        self.assertIn("strict = false", output)

    def test_line_preprocessor_and_quoted_comment_markers(self):
        hidden = "\n".join("    //$$ " + line for line in RULE.splitlines())
        marker = '"//$$ /*$$ RuleFactory.of( $$*/"'
        active = RULE.replace("realId", "active").replace("false", marker)
        output, names = convert(active + "\n" + hidden, CATEGORIES)
        self.assertEqual(list(names), ["active", "realId"])
        self.assertIn(marker, output)
        with self.assertRaisesRegex(ValueError, r"IGNYSettings.java:7: realId: unsupported"):
            convert(active + "\n" + hidden.replace("false", "unknown()"), CATEGORIES)

    def test_listener_quotes_and_category_forms(self):
        source = RULE.replace("update(v);", r"""update('"', '\'', ')'); /* ) */""")
        source = source.replace("FEATURE", 'IGNYRuleCategory.FEATURE, RuleCategory.SURVIVAL, "custom"')
        source = source.replace(".build()", ".addSilenceValidator(v -> check(v)).build()")
        output, _ = convert(source, {**CATEGORIES, "SURVIVAL": "survival"})
        self.assertIn('categories = {"IGNY", "feature", "survival", "custom"}', output)

    def test_numeric_literals(self):
        for value, result in [
            ("36_000", "int realId = 36000"), ("12_000_000_000L", "long realId = 12000000000L"),
            ("-1.25f", "float realId = -1.25f"), ("2.5e-3D", "double realId = 2.5e-3D"),
            ("0.5", "double realId = 0.5"), ('"1_000L"', 'String realId = "1_000L"'),
        ]:
            with self.subTest(value=value):
                output, _ = convert(RULE.replace("false", value), CATEGORIES)
                self.assertIn(result + ";", output)
                self.assertIn("strict = false", output)

    def test_enum_and_permission_defaults(self):
        with TemporaryDirectory() as tmp:
            src = Path(tmp)
            write_inputs(src, TYPE_INPUTS)
            types = load_types(src)
            for value, default, options in [
                ("LinkedContainerSetting.ONLY_LINK", "only_link", '"false", "only_link", "true"'),
                ("CommandPermissionLevel.OPS", "ops", '"ops", "2", "3"'),
                ('CommandPermissionLevel.of("2")', "2", '"ops", "2", "3"'),
            ]:
                with self.subTest(value=value):
                    output, _ = convert(RULE.replace("false", value), CATEGORIES, types=types)
                    self.assertIn(f'String realId = "{default}";', output)
                    self.assertIn("options = {" + options + "}", output)
                    self.assertNotIn("strict =", output)
            for invalid in ('CommandPermissionLevel.of("5")', "LinkedContainerSetting.MISSING"):
                with self.assertRaisesRegex(ValueError, "realId: unsupported default"):
                    convert(RULE.replace("false", invalid), CATEGORIES, types=types)

    def test_enum_change_and_ambiguous_source(self):
        with TemporaryDirectory() as tmp:
            src = Path(tmp)
            write_inputs(src, TYPE_INPUTS)
            path = src / "moved/LinkedContainerManager.java"
            path.write_text("enum LinkedContainerSetting { FALSE, NEW_MODE, TRUE, }", encoding="utf8")
            source = RULE.replace("false", "LinkedContainerSetting.NEW_MODE")
            output, _ = convert(source, CATEGORIES, types=load_types(src))
            self.assertIn('options = {"false", "new_mode", "true"}', output)
            path.write_text("enum LinkedContainerSetting { FALSE(1) }", encoding="utf8")
            with self.assertRaisesRegex(ValueError, "unsupported LinkedContainerSetting"):
                load_types(src)
            (src / path.name).touch()
            with self.assertRaisesRegex(ValueError, "found 2"):
                load_types(src)

    def test_integer_strictness_depends_on_suggestions(self):
        source = RULE.replace("Boolean", "Integer").replace("false", "-1")
        output, _ = convert(source, CATEGORIES)
        self.assertIn("public static int realId = -1;", output)
        self.assertIn("strict = false", output)
        source = source.replace(".build()", ".addOptions(-1, 0, 1).setCommand().build()")
        output, _ = convert(source, CATEGORIES)
        self.assertIn('options = {"-1", "0", "1"}', output)
        self.assertIn('"command"', output)
        self.assertNotIn("strict =", output)

    def test_reject_incomplete_exports(self):
        for source in ["", RULE * 2, RULE.replace("false", "unknown()"),
                       RULE.replace("FEATURE", "Other.FEATURE"), RULE.replace("false", "010"),
                       RULE.replace(".build()", ".addOptions(1,,2).build()"),
                       RULE.replace("addCategories", "unknown"), RULE.replace(".build()", "")]:
            with self.subTest(source=source), self.assertRaises(ValueError):
                convert(source, CATEGORIES)


if __name__ == "__main__":
    unittest.main()
