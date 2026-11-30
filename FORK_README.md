# Mesh Expressive — hardened community fork

This repository is a security-hardening fork of the supplied Mesh Expressive source. It is not an official product of the Moscow Electronic School, the original project author, or public authorities.

## What changed

See [SECURITY_AUDIT.md](SECURITY_AUDIT.md) for the exact changes and limitations. The main changes are strict HTTPS policy, fail-closed encrypted session storage, stricter APK certificate verification, and tighter WebView navigation/cookie settings.

## Build

Requires JDK 17 and Android SDK. From the repository root:

```bash
./gradlew testDebugUnitTest
./gradlew assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`.

A GitHub Actions workflow builds and uploads the APK as an artifact. Pushing a version tag such as `v2.9.3-secure.1` creates a GitHub Release with the built APK attached.

## Signing warning

The automated APK is debug-signed. It cannot normally update the original author's signed app. For a production release, configure a private release keystore in GitHub Actions secrets and never commit signing keys to this repository.
