# Host integration contract

| Field | Value |
| --- | --- |
| Saver ID | `jellyfish-tides` |
| Repository | `jeremykenedy/jellyfish-tides` |
| Package | `com.jeremykenedy.jellyfishtides` |
| Dream | `com.jeremykenedy.jellyfishtides/.TidesDreamService` |
| Settings | `com.jeremykenedy.jellyfishtides/.SettingsActivity` |
| APK | `jellyfish-tides.apk` |
| Checksum | `jellyfish-tides.apk.sha256` |
| Preview | `res/drawable-nodpi/screensaver_preview.jpg` |
| Schema | `content://com.jeremykenedy.jellyfishtides.settings/schema` |
| Values | `content://com.jeremykenedy.jellyfishtides.settings/settings` |

Use [the 1.0.0 release](https://github.com/jeremykenedy/jellyfish-tides/releases/tag/v1.0.0) and verify the APK against its checksum. The signing certificate SHA256 is `692beeb98d46e78a086b1001538a0b99f8fedb0f5fbe8bbc03f3688bd8d0d717`.

Query the provider for accepted values, then write one key at a time. Settings apply when the next preview or dream begins.

```sh
adb -s YOUR_TV_IP:5555 shell content query --uri content://com.jeremykenedy.jellyfishtides.settings/schema
adb -s YOUR_TV_IP:5555 shell content update --uri content://com.jeremykenedy.jellyfishtides.settings/settings --bind key:s:scene --bind value:s:bloom
```

The provider exposes only visual preferences. Fire TV UI discovers the installed DreamService independently of its download catalog. For a new catalog pin, check the exact release size and digest, regenerate the preview from the reviewed scene, and verify selection, preview and Back on TV. The Toolkit registry uses the same ID, component and APK name.

The preview activity is `com.jeremykenedy.jellyfishtides/.PreviewActivity`. API 23 is the minimum. The release APK has 31712290 bytes. Its SHA-256 digest is `26f5b7539da83266e75eb0374fd0fab9b725aad1ccf5227f3423dc905b6822d6`.
