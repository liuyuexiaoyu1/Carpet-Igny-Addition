import unittest

from export_rules import convert

RULE = '''public static final RuleAccessor<Boolean> TEST = register(
    RuleFactory.of("realId", false)
        .addCategories(FEATURE)
        .addListener((s, v) -> { update(v); })
        .build()
);'''
CATEGORIES = {"IGNY": "IGNY", "FEATURE": "feature"}


class ExportTests(unittest.TestCase):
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
