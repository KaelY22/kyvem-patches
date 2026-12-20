# Kael Patches

Universal patches for Morphe, for Kael's apps.

## Includes

- **Rename App**: changes the app's `android:label` to the name given in the `App name` option (for example `Instagram ⌬`).

## Usage

Source for Morphe Manager:

```
https://raw.githubusercontent.com/KaelY22/kael-patches/main/patches-bundle.json
```

Direct bundle: [patches-1.0.0.mpp](https://github.com/KaelY22/kael-patches/releases/download/1.0.0/patches-1.0.0.mpp)

## Build

```bash
./gradlew :patches:build
```

The `.mpp` ends up in `patches/build/libs/`.

## Credits

Based on `RenameAppPatch` and `ManifestUtils` from [Nai's Extra Patches](https://github.com/Nai64/Nai64ExtraPatches), GPLv3.
