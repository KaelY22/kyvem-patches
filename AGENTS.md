# kyvem-patches

Morphe universal patch bundle for Kael's apps (companion source for morphe-auto). Kotlin + Gradle, `app.morphe.patches` plugin 2.1.2, GPLv3.

## Layout

- `patches/src/main/kotlin/patches/universal/manifest/`: `ManifestUtils.kt` (NS_ANDROID, `applicationOrNull()`), `RenameAppPatch.kt`, `MakeAppDebuggablePatch.kt`, `AllowBackupPatch.kt`.
- `patches/src/main/kotlin/patches/universal/ui/`: `AllowScreenshotsPatch.kt` (bytecode patch, removes `FLAG_SECURE`).
- `gradle/libs.versions.toml`: REQUIRED by the plugin (error `Catalog named libs doesn't exist` if missing). Copied from Nai64ExtraPatches.
- `patches-bundle.json`: `version`, `download_url` → release asset `releases/download/<ver>/patches-<ver>.mpp`, `created_at`, `description`. Do not add `signature_download_url`.
- `patches-<ver>.mpp` also committed at repo root.
- Do NOT touch `patches/build.gradle.kts` dependency list: patches are pure manifest/resource/bytecode, no libs.

## Building & releasing

```bash
GITHUB_ACTOR=KaelY22 GITHUB_TOKEN=$(gh auth token) ./gradlew :patches:build --console=plain
cp patches/build/libs/patches-<ver>.mpp .
# bump gradle.properties version + patches-bundle.json + README
git add -A && git commit && git push
gh release create <ver> patches-<ver>.mpp --title "KYVEM Patches <ver>" --notes "..."
```

- The `GITHUB_TOKEN` env is needed by Gradle to read `maven.pkg.github.com/MorpheApp/registry` (needs `write:packages`/`read:packages`; `gh auth token` works).
- Java (morphe-desktop.jar) does not honor `HTTP(S)_PROXY` env vars: it fetches raw.githubusercontent.com directly, while curl goes through WARP. After pushing `patches-bundle.json`, GitHub raw caches `max-age=300` — wait ~5 min or test with `-Dhttps.proxyHost=127.0.0.1 -Dhttps.proxyPort=40000` (or `java -Dhttps.proxyHost=...`). Otherwise the JAR resolves the old version.
- Deprecation warnings (`resourcePatch`, `bytecodePatch`, `document`, `classDefForEach`, `mutableClassDefBy`) are harmless.

## Patches (1.1.0, ported 1:1 from Nai64/Nai64ExtraPatches, GPLv3)

- `Rename App` — `android:label` from string option `appLabel` (default off).
- `Allow Screenshots` — removes `FLAG_SECURE` before Activity/Window addFlags/setFlags (Nai64 `ui/AllowScreenshotsPatch.kt`; NOT the opposite `BlockScreenshotDetectionPatch`).
- `Make App Debuggable` — `android:debuggable="true"` (Manifest category).
- `Allow Backup` — `android:allowBackup="true"` (no description in source, shows null in Morphe).
- `default = false` on the new ones: users enable them per app in the options file / GUI selection.
- AMOLED Theme and Force Dark Mode were deliberately left out (Kael didn't want the risk).

## How morphe-auto consumes it

- `morphe_engine/patch.py` passes `-p <source>` per bundle; Morphe caches by version (`~/.local/share/morphe-auto/morphe-data/patches/json-raw.githubusercontent.com-090d47dcab55/v<ver>__patches-<ver>.mpp`), so a new `patches-bundle.json` version auto-downloads. No config change needed in morphe-auto for a new bundle version.
- morphe-auto `auto` mode only enables `Rename App` from KYVEM Patches; the new patches must be selected per app (selective mode/GUI) or in config.
