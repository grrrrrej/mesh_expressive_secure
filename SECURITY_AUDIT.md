# Mesh Expressive — security review and hardening notes

This fork is based on the source archive supplied for review. The changes below are defensive hardening; they do not prove the application is safe or guarantee compatibility with every regional school portal.

## Changes applied in this fork

1. **Cleartext network traffic disabled**
   - `AndroidManifest.xml`: `usesCleartextTraffic=false`.
   - `network_security_config.xml`: cleartext disabled globally and user-installed CA certificates are no longer trusted by this app's base config.
   - Custom region URLs beginning with `http://` are rejected by `RegionConfig.normalizeBaseUrl`.
2. **Encrypted session storage fails closed**
   - `SessionManager` no longer falls back to plaintext `SharedPreferences` if Android Keystore/encrypted preferences cannot be opened. It throws a clear error instead of writing credentials without encryption.
   - This may require the user to repair/reset the app's local secure storage and sign in again on devices with a broken Keystore.
3. **APK update certificate verification fails closed**
   - `UpdateAvailableDialog` now rejects an APK if either the installed app or downloaded APK has no readable signing-certificate digest. Previously, missing digest metadata passed verification.
4. **WebView hardening**
   - Mixed-content loading is disabled.
   - Third-party cookies are disabled.
   - Top-level WebView navigation is restricted to HTTPS and configured/known school domains; unrelated links are opened outside the privileged WebView.
5. **Reproducible CI build path**
   - Gradle wrapper is pinned to 8.4 to match Android Gradle Plugin 8.3.2.
   - GitHub Actions runs unit tests and builds a debug APK; version tags (`v*`) attach the APK to a GitHub Release.

## Findings from the supplied source

| Area | Source observation | Assessment |
|---|---|---|
| Network policy | App manifest and network security config originally permitted cleartext HTTP | High risk; hardened in this fork |
| Session storage | Original `SessionManager` could fall back to plaintext preferences after encrypted storage failed | High risk; hardened to fail closed |
| APK updater | Original certificate check treated empty certificate digest sets as success | High risk; hardened to reject |
| WebView | JavaScript bridge was exposed while arbitrary HTTP(S) top-level navigation was allowed; mixed content and third-party cookies were enabled | High risk; restricted, but requires device testing |
| Diagnostics | Region diagnostics log request/response context; review/redaction should be tested against real logs | Needs further review |
| OAuth/API | Source contains OAuth and API clients; static source inspection alone cannot establish every runtime destination or prove that no credentials ever reach an unintended host | Not certified |

## Important compatibility and installation notes

- This CI workflow produces a **debug-signed APK**. It is suitable for testing, not as a trusted public production release.
- A debug-signed APK generally cannot update an installation signed by the original author's private release key. To install this fork, uninstall the previous app first (this can erase local app data) or configure a release keystore that you own and preserve securely.
- Do not commit `keystore.properties`, keystore files, OAuth secrets, access tokens, or real student data.
- Disabling third-party cookies and HTTP may affect some regional login/test flows. Test sign-in, homework/test execution, file downloads, and each supported region on a spare device/account before daily use.
- The source package included prebuilt APKs under `releases/`; those binaries were removed from this fork package so that users do not mistake old, unverified builds for the hardened build.

## Verification status

The source changes were inspected and basic repository checks were run. A full Android Gradle build could not be completed in the current environment because the Gradle distribution was not cached and outbound network access was unavailable. The GitHub Actions workflow is included to perform the actual build in GitHub's hosted runner. Until CI passes and the app is tested on a device, this fork must be considered **unverified**.
