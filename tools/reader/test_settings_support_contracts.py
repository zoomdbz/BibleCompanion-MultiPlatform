"""Source-only checks for Options support controls; device testing runs in CI."""

from pathlib import Path
import unittest


ROOT = Path(__file__).resolve().parents[2]
APP = (ROOT / "shared/src/commonMain/kotlin/com/dividesbyzer0/biblecompanion/AppRoot.kt").read_text("utf-8-sig")
SETTINGS = APP.split("fun SettingsScreen(", 1)[1].split("private fun SectionHeader(", 1)[0]
ABOUT = APP.split("fun AboutScreen(", 1)[1].split("// -------------------- Generic Notes Screen", 1)[0]


class SettingsSupportContracts(unittest.TestCase):
    def test_donate_is_android_only_and_last_in_options(self):
        guard = SETTINGS.index("if (!isApplePlatform) {\n        OutlinedButton(onClick = { platformOpenUrl(ctx, \"https://wordinlight.org/donate\")")
        self.assertGreater(guard, SETTINGS.index("Res.string.share_app"))
        self.assertEqual(SETTINGS.count("Res.string.donate_button"), 1)
        self.assertGreater(SETTINGS.index("Res.string.donate_button"), guard)

    def test_about_ends_with_ministry_link_on_both_platforms(self):
        link = ABOUT.index("platformOpenUrl(ctx, \"https://wordinlight.org/\")")
        self.assertGreater(link, ABOUT.index("Res.string.share_app"))
        self.assertIn("Res.string.ministry_link", ABOUT[link:])
        self.assertNotIn("isApplePlatform", ABOUT[ABOUT.index("Res.string.share_app"):])

    def test_rate_and_share_controls_keep_existing_platform_routes(self):
        self.assertIn("Res.string.rate_app", SETTINGS)
        self.assertIn("Res.string.share_app", SETTINGS)
        self.assertIn("val url = if (isApplePlatform)", SETTINGS)
        self.assertIn("https://apps.apple.com/us/app/bible-companion-offline/id6763134690", SETTINGS)
        self.assertIn("https://play.google.com/store/apps/details?id=com.dividesbyzer0.biblecompanion", SETTINGS)
        self.assertIn("https://wordinlight.org/biblecompanion", SETTINGS)
        self.assertIn("platformShareText(", SETTINGS)


if __name__ == "__main__":
    unittest.main()
