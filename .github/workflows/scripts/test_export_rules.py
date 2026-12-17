import unittest
from pathlib import Path
from tempfile import TemporaryDirectory

from export_rules import convert, main

RULE = '''public static final RuleAccessor<Boolean> TEST = register(
    RuleFactory.of("realId", false)
        .addCategories(FEATURE)
        .addListener((s, v) -> { update(v); })
        .build()
);'''
CATEGORIES = {"IGNY": "IGNY", "FEATURE": "feature"}


class ExportTests(unittest.TestCase):
    def test_moved_inputs_keep_database_paths(self):
        with TemporaryDirectory() as tmp:
            src = Path(tmp) / "src"
            out = Path(tmp) / "out"
            inputs = {
                "new/settings/IGNYSettings.java": RULE,
                "other/IGNYRuleCategory.java": 'String IGNY = "IGNY"; String FEATURE = "feature";',
                "assets/new_id/lang/en_us.json": '{"carpet.rule.realId.desc": "Example"}',
            }
            for name, content in inputs.items():
                path = src / name
                path.parent.mkdir(parents=True, exist_ok=True)
                path.write_text(content, encoding="utf8")
            main(out, src)
            java = out / "src/main/java/com/liuyue/igny/IGNYSettings.java"
            lang = out / "src/main/resources/assets/carpet-igny-addition/lang/en_us.json"
            self.assertNotIn("package ", java.read_text("utf8"))
            self.assertIn("Example", lang.read_text("utf8"))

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
        output = convert(source, CATEGORIES)
        self.assertEqual(output.count("@Rule("), 1)
        self.assertIn('categories = {"IGNY", "feature"}', output)
        self.assertIn("public static boolean realId = false;", output)
        self.assertNotIn("strict =", output)

    def test_options_and_flags(self):
        source = RULE.replace("Boolean", "String").replace("false", '"a,b"').replace(
            ".build()", '.addOptions("a,b", "c").setClient().setLenient().build()')
        output = convert(source, CATEGORIES)
        self.assertIn('options = {"a,b", "c"}', output)
        self.assertIn('"client"', output)
        self.assertIn("strict = false", output)

    def test_reject_incomplete_exports(self):
        for source in ["", RULE * 2, RULE.replace("false", "unknown()"),
                       RULE.replace("addCategories", "unknown"), RULE.replace(".build()", "")]:
            with self.subTest(source=source), self.assertRaises(ValueError):
                convert(source, CATEGORIES)


if __name__ == "__main__":
    unittest.main()
