# WaveStream-1.0.21.apk — REA Decompilation Report

## Target Artifact
- **File**: `C:\Users\intel\Downloads\Decom\WaveStream-1.0.21.apk`
- **Size**: `54,597,584` bytes
- **SHA-256**: `9c90eba0ba2aa3020f57a6d8e834e0b90ba015c9afb9f80d4039f735c343cd52`
- **Package**: `com.wavestream.app` (`versionName: "1.0.21"`, `versionCode: 87`, `minSdk: 23`, `targetSdk: 34`, `compileSdk: 36`)
- **Signing (`inspect_apk_signature`)**: v1 (`META-INF/CERT.SF`, `META-INF/CERT.RSA`) and v2 schemes declaring an Android Debug RSA certificate (`CN=Android Debug, O=Android, C=US`, SHA-256 `977af0013302df4502635ac5dbc4b85b6d0ebc6b959999d83e6c9d05c9fb1316`, `self_consistent: true`; signature authenticity not cryptographically verified).
- **Archive & Code Scope**: `3,193` archive entries (`8` DEX files `classes.dex`–`classes8.dex`, `21,291` JADX classes, `3,192` resources, `34` manifest components, `flutter_detected: false`).

## REA Evidence Summary
- `inspect_artifact`: `ev_ae7c28600286da102b00ba3f862d42807141c4846b26ba55f36d0b566142ee91` (parent `ev_ac0bf6d5fe8f985b6391fb7937bfca767a05e4bc7c14f46cc52033375d0d4e00`)
- `inspect_apk_signature`: `ev_53f4c3269b8fe282ab25ce98e50fea25c3da4dab208b31d94c2fd94b65e089ae`
- `identify_flutter_build`: `ev_4cbd0bff8f4ce7977de1419bdfabb5bd298b39eed347accfd0858e16435f4736`
- `inspect_android_package`: `ev_3177b0fa3d1301e37f9de65afafc9a2183f610264a3c9ee0f2d14f9187aa6674`
- `inspect_android_jni_bindings`: `ev_6c3fe39dcb832c1591e2ade511f9539500f960f81e8d0f14bfdfe50817b43a70`
- `inspect_go_binary` (`lib/arm64-v8a/libgojni.so`): `ev_20e39ef21d22bde9cf532a927221e1860b57cb6235b78aed05e5c898cb12e1d7`
- Selective class/method decompilation via REA (`jadx-headless-mcp 0.8.0`): `64` core classes and named inner classes written under `sources/`.

## Architecture & Observed Components

1. **CloudStream 3 Base + WaveStream Customization (`com.lagradost.cloudstream3.*`)**
   - `WaveStreamApp` (`Application` subclass) clears app cache on version-code changes (`wavestream_build_guard` pref, code `87`), schedules `WaveNotifyWorker` (6h periodic WorkManager check), initializes `RemoteConfig` on a background thread, and sets a crash-restart `ExceptionHandler`.
   - `AdLockActivity` is the main launcher (`ACTION_MAIN` / `LAUNCHER`) and deep-link handler (`wavestream://verified`), gating mobile flows behind `VerifyPrefs` (nonces/HMAC-SHA256 verification tokens, grace/outage windows, or TV-mode PIN `1111` / auto-verify) before launching `AccountSelectActivity` -> `MainActivity`.
   - `MainActivity` integrates `WaveStats` (foreground/background/heartbeat), `WaveAds`, `WaveUpdater`, `WaveDefaults`, `RemoteUi` (remote block/announcement dialogs), and `PluginPopupGuard` (intercepts `getSystemService("window")` and strips unexpected overlays created from plugin classloaders).

2. **Signed Remote Configuration & Networking**
   - `RemoteConfig` fetches JSON from `WaveApi` (`https://api.wavestream.lol/v1/config`, `https://api.wavestream.cc/v1/config`, and fallback mirrors `https://wavestream.lol/cfg/config.json`, `https://wavestream-website.rukoy.workers.dev/cfg/config.json`) and verifies signatures against two hardcoded ECDSA P-256 public keys (`PUBLIC_KEYS_B64`).
   - `WaveHttp` wraps OkHttp with automatic DNS fallback from system DNS to Google DoH and Cloudflare DoH.
   - `WaveUpdater` downloads updates from remote `apk_urls`, checks exact file size and SHA-256 before launching installation via `FileProvider` (`com.wavestream.app.provider`); `PackageInstallerService` / `ApkInstaller` also provide `PackageInstaller.Session` updates.

3. **Extensions, Ads & Telemetry**
   - `RepositoryManager` configures built-in extension repositories (`CNC Verse`, `Phisher Repo`, plus remote config repos) and applies remotely disabled provider lists (`RemoteConfig.applyBlockedProviders`).
   - `WaveAds`, `WaveAdActivity`, `WaveBrowserActivity`, and `AdMavenBridge` coordinate in-app WebView ad breaks, direct links, verification pages/games, and AdMaven interstitials; Mintegral SDK activities (`com.mbridge.msdk.*`) are also declared in `AndroidManifest.xml`.
   - `WaveStats` and `WaveReport` send install/heartbeat/ad/play events (`/v1/ev`, `/v1/ad`) and provider failure reports (`/v1/report`) using a randomly generated install ID stored in `wavestream_stats`.

4. **Native & Embedded Runtimes (`lib/arm64-v8a`, `lib/armeabi-v7a`)**
   - **TorrServer (`libgojni.so`, `torrServer.TorrServer`)**: Go `go1.23.0` (`gobind/gobind`) embedding `github.com/tsynik/torrent`, `anacrolix/dht/v2`, `gin`, and `bbolt`.
   - **QuickJS (`libquickjs.so`, `app.cash.zipline.QuickJs` / `JniCallChannel`)**: Zipline QuickJS JavaScript engine.
   - **Media (`libmedia3ext.so`, `libmediainfo.so`, `libav*.so`, `libsw*.so`)**: NextLib Media3 FFmpeg decoders and MediaInfo.
   - **TLS (`libconscrypt_jni.so`, `org.conscrypt.NativeCrypto`)** & **Graphics (`libandroidx.graphics.path.so`)**.

## Output Files
- `AndroidManifest.xml` — Decoded binary manifest from `inspect_android_package`
- `go-build-info-libgojni.txt` — Go build info & module dependency list from `inspect_go_binary`
- `jni-bindings-summary.txt` — All 349 DEX native declarations and 698 ABI bindings from `inspect_android_jni_bindings`
- `sources/` — 64 decompiled `.java`/`.smali` files for WaveStream's custom and core integration classes

## Unassessed / External Scopes
- Standard upstream CloudStream 3 UI/extractor classes and third-party SDKs (remaining ~21,227 classes) were indexed/searchable via JADX rather than bulk-exported method-by-method.
- Native `.so` machine-code disassembly was not performed (Ghidra/IDA are not configured).
- `res/values*/strings.xml` resource table decoding via `apktool` was not performed (`apktool` is not installed).
