# KYVEM Patches

Universal patches for Morphe, for KYVEM apps.

## Includes

- **Rename App**: changes the app's `android:label` to the name given in the `App name` option (for example `Instagram ⌬`).
- **Allow Screenshots**: removes `FLAG_SECURE` from the window flags so screenshots/recording are allowed.
- **Make App Debuggable**: sets `android:debuggable="true"` so debuggers and profiling tools can attach.
- **Allow Backup**: sets `android:allowBackup="true"`.

## Usage

Source for Morphe Manager:

```
https://raw.githubusercontent.com/KaelY22/kyvem-patches/main/patches-bundle.json
```

Direct bundle: [patches-1.1.0.mpp](https://github.com/KaelY22/kyvem-patches/releases/download/1.1.0/patches-1.1.0.mpp)

## Build

```bash
./gradlew :patches:build
```

The `.mpp` ends up in `patches/build/libs/`.

## Credits

Based on `RenameAppPatch`, `ManifestUtils`, `AllowScreenshotsPatch`, `MakeAppDebuggablePatch` and `AllowBackupPatch` from [Nai's Extra Patches](https://github.com/Nai64/Nai64ExtraPatches), GPLv3.
