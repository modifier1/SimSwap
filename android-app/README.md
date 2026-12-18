# SimSwap Android app (bootstrap)

Target device: Redmi 10, 4 GB RAM, Android 13.

## Planned modes
- **Online:** upload a user-selected image to a separately deployed GPU inference API. The API URL is intentionally not configured yet.
- **Offline:** run a compact on-device image model through LiteRT/ONNX Runtime Mobile only after a compatible model is exported, validated, and licensed. No offline model is bundled in this bootstrap.

The full SimSwap PyTorch pipeline is not expected to run reliably on a 4 GB Redmi 10. The first mobile milestone is image-only; video processing is deferred to the online service.

## Build
Open this directory in Android Studio (Giraffe or newer) with JDK 17 and Android SDK 35. Sync Gradle, then build the debug variant.

## Current status
This is an app shell, not a finished APK. Image selection and mode selection are wired into the UI; inference, upload, model packaging, and end-to-end tests remain to be implemented.

## Privacy and consent
Only process images the user owns or has permission to edit. The online mode must clearly disclose upload and retention behavior before release. Do not upload anything until a real HTTPS endpoint and consent flow are configured.

## License
The upstream SimSwap repository states CC-BY-NC 4.0. Review that license and all model/weight licenses before redistributing or commercial use.
