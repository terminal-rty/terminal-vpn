# Terminal VPN — Project Progress

> This file lets a new chat continue exactly where we stopped. Update it after every phase.

## Project
- Goal: Personal Android VPN/proxy client named **Terminal**, based on **v2rayNG** (GPL-3.0).
- Base: `github.com/2dust/v2rayNG`, latest stable release at planning time: **v2.3.15** (checked 2026-12-24).
- Target: ARM64 Android phone (`arm64-v8a` APK built on GitHub Actions, NOT locally).
- User: beginner; speaks Persian. Reply in simple Persian. Work in phases, stop after each phase.
- Never commit secrets, keystores, tokens, or the user's server configs.

## Environment (as found in Phase 1)
- Working dir: `/root/projects/termvpn` (empty, not a git repo).
- Ubuntu (proot) on ARM64 Android. No `java`, no `gradle`, no `git`, no `gh` locally. `curl`, `unzip`, `python3`, `apt-get` exist.
- Only build path is GitHub Actions. Local machine is only for editing files + git push.

## Base repo facts (v2.3.15)
- Layout: `V2rayNG/` (Android app module, Gradle Kotlin DSL), `AndroidLibXrayLite/` (submodule), `hev-socks5-tunnel/` (submodule, compiled by `compile-hevtun.sh` into `libs/`).
- Upstream CI: `.github/workflows/build.yml` builds split APKs (`arm64-v8a`, `armeabi-v7a`, `x86`, `universal`) but needs signing secrets (`APP_KEYSTORE_BASE64`, `APP_KEYSTORE_PASSWORD`, `APP_KEYSTORE_ALIAS`, `APP_KEY_PASSWORD`).
- Our CI plan: own workflow without secrets first (debug-signed, installable), later optional release signing with a user-owned keystore stored only in GitHub Secrets.
- Source repo has `AGENTS.md` / `CLAUDE.md` / `GEMINI.md` / `CR.md` — READ these in Phase 2 before changing anything.

## Phases
- [x] **Phase 1 — Plan** (done): plan written, progress file created.
- [x] **Phase 2 — Get the source**: install `git` locally; download v2rayNG v2.3.15 + submodules at their pinned commits; init local git repo; create/connect GitHub repo (user creates empty repo + provides fine-grained PAT scoped to that repo only); push `master`.
- [x] **Phase 3 — First unchanged APK build on GitHub**: add a secret-free workflow that runs the upstream build (hevtun compile, libv2ray.aar download, `assembleDebug` or debug-signed release) and uploads an `arm64-v8a` APK artifact; user downloads artifact from Actions and installs it.
- [ ] **Phase 4 — New UI + branding** (in progress):
  - Keep ALL networking: Xray-core integration, Android `VpnService`, tun2socks/hev-socks5-tunnel, routing, DNS, config parsing.
  - Keep/verify features: VMess, VLESS (incl. REALITY), Trojan, Shadowsocks, Hysteria2; import from clipboard/QR/subscription + subscription update; server list, delay test (single/all), sort by delay; connect/disconnect; live speed & traffic; logs; per-app proxy; routing rules; DNS settings.
  - Terminal look: monospace font, sharp corners (no rounded cards), ASCII borders, `>` prompts, blinking cursor, status line like `[ CONNECTED ]`.
  - Two themes: dark (black bg, green text), light (white bg, green text).
  - Languages: English + Persian (RTL).
  - App name "Terminal", new package id (propose: `com.termvpn.terminal`), new icon.
  - Keep GPL-3.0 `LICENSE` and copyright notices; keep source available (GPL compliance).
- [ ] **Phase 5 — Testing**: CI build, install on phone, test protocols, imports, subscriptions, delay tests/sort, connect/disconnect, speed/traffic, logs, per-app proxy, routing, DNS, both themes, both languages/RTL, icon/name/package id. Fix issues found.

## Secrets handling
- Token for git push: store ONLY outside the repo (e.g. `~/.git-credentials` with 600 perms or env var). Never in files, never in remote URL committed anywhere.
- Keystore/signing credentials (if used): GitHub Secrets only.
- User's VPN configs: never in repo or CI logs.

## Current status (resume notes)
- Phase 1, 2, 3 done.
  - Repo `terminal-rty/terminal-vpn` (public), branch `master`. Pushed commits: `83c8c34` import, `ccce6cb` progress, `9a0a5c5` CI workflow, `f4610eb` gradle-wrapper.jar. Remote `origin` = https://github.com/terminal-rty/terminal-vpn.git (token from `~/.config/termvpn/gh_token`, never committed).
  - CI workflow `.github/workflows/build.yml` builds `assemblePlaystoreRelease` signed via secrets (`APP_KEYSTORE_BASE64`, `APP_KEYSTORE_PASSWORD`, `APP_KEYSTORE_ALIAS`, `APP_KEY_PASSWORD`), uploads 4 APK artifacts (`arm64-v8a`, `armeabi-v7a`, `x86_64`, `universal`); `workflow_dispatch` with `release_tag` publishes GitHub Release with APKs + `SHA256SUMS.txt`. AAR `libv2ray.aar` downloaded from `2dust/AndroidLibXrayLite` tag `v26.10.31` (gitlink `2ffe5f79`); NDK injected by sed. Signing key local copy `~/.config/termvpn/android_keystore.jks` + `keystore.env` (outside repo, 600). Verified APK signing cert `CN=Terminal, ...` SHA-256 `d12ab1092ecaffd0cddf325a59bcea59a3815c6976c4737902d5fdfc749c6815`.
  - First CI run `51585639008` succeeded: all 4 signed APKs built; arm64 APK contains `libgojni.so`, `libhev-socks5-tunnel.so`, `libhevsockstun.so`, `libmmkv.so`.
- Phase 4 UI work in working tree (not committed yet):
  - Branding: `applicationId = "com.terminal.vpn"` (namespace stays `com.v2ray.ang`), `app_name` & all `v2rayNG` strings -> `Terminal` in all 10 `values*/strings.xml` locales, `res/xml/shortcuts.xml` targetPackage -> `com.terminal.vpn`, `Utils.isXray()` -> `true` (keeps Xray-core/REALITY/XTLS under new package).
  - Icons: all `mipmap-*/ic_launcher*.png`, `ic_banner*.png`, `drawable-*/ic_stat_*.png` regenerated as green `>_` terminal prompt glyph on black (Python PIL script `/tmp/opencode/gen_icons.py`); `ic_launcher_background` black; theme window bg dark `#FF000000`.
  - Font: `res/font/vazir_code_hack.ttf` (Vazir Code Hack, Persian monospace, public domain/Bitstream license) + `licenses/VAZIR_CODE_LICENSE.txt`.
  - Theme: `ui/compose/Theme.kt` rewritten: Terminal dark (black bg, green #33FF66 text) and light (white bg, dark green text) schemes, all shapes RectangleShape, all typography on Vazir Code monospace, dynamic color disabled, `ThemeManager.setThemeMode` persists `PREF_UI_MODE_NIGHT`, default mode "2" (dark); SettingsActivity default aligned to "2".
  - New `ui/compose/Terminal.kt`: `TerminalRule`, `BlinkingCursor`, `TerminalPrompt`, `TerminalToggleLabel`, `TerminalSwitch`, `TerminalLogLine`, `TerminalAlertDialog` (sharp border, `>` title, blinking cursor, ASCII rules).
  - Restyled: `Compose/Components.kt` AppTopBar (`> title █` + divider, all screens inherit), AppListItem checkbox -> `[x]/[ ]`; `MainBottomBar.kt` (`[ CONNECTED ]`/`[ OFFLINE ]` + blinking cursor + `> status`, square FAB, keeps test-current-server click & toggle action); `SnackBar.kt` (rectangle, green border, `> ` prefix, toast bg black in both themes); `Dialog.kt` (all dialogs use `TerminalAlertDialog`, terminal radio list); `SettingsItem.kt` Switch -> `TerminalToggleLabel`; `MainDrawer.kt` (`> TERMINAL █` header, `> ` menu labels); `MainGroupTab.kt` & `MainServerPager.kt` & `MainSubscriptionInfo.kt` rounded clips -> rectangle; `NotificationManager.kt` (title `> name`, content `[ CONNECTED ]`, speed lines `> ...`).
  - Added keys `terminal_status_connected`/`terminal_status_offline` to all `values*/strings.xml` (untranslatable, English literal).
- CI fix history: `51589650365` failed (RectangleShape import package), `51590411823` failed (Shapes needs CornerBasedShape), `51591062228` SUCCESS: all 4 signed APKs built after UI overhaul (commit `014af45`).
- README.md rewritten bilingual (Persian RTL + English), GPL/credits kept.
- Version bumped: `versionCode = 1`, `versionName = "1.0.0"` (new package `com.terminal.vpn`).
- Release workflow dispatch run `51592101656` SUCCESS (commit `4af4adf`): GitHub Release `v1.0.0` published at https://github.com/terminal-rty/terminal-vpn/releases/tag/v1.0.0 with `Terminal-v1.0.0-{arm64-v8a,armeabi-v7a,x86_64,universal}.apk` + `SHA256SUMS.txt`. Downloaded arm64 APK (32.6 MB) and verified signature cert `CN=Terminal` SHA-256 `d12ab1092ecaffd0cddf325a59bcea59a3815c6976c4737902d5fdfc749c6815` (same key as first build).
- Remaining: user manual phone testing (protocols, import/subscription, delay test/sort, connect/disconnect, speed/traffic, logs, per-app proxy, routing/DNS/geo, themes, fa/en RTL, icon/name). No automated device/emulator checks run (no emulator in this environment -> `Not run`). Keep same signing key for future releases; build via `gh workflow run build.yml -R terminal-rty/terminal-vpn -f release_tag=vX.Y.Z --ref master`.

## Update — v1.0.1 (2026-12-24)
- User reported "App not installed as package appears to be invalid" when installing `Terminal-v1.0.0-universal.apk`. APK was verified valid locally (zip OK, apksigner v2 OK, manifest identical to upstream v2rayNG except version/pkg). Suspected corrupted 72MB download or vendor check; advised arm64 APK.
- User chose new app icon (green neon terminal/globe/`TERMINAL` artwork, source decoded from chat to `/tmp/opencode/icon_source.jpg` 1254x1254). Regenerated all `mipmap-*/ic_launcher*.png`, `ic_launcher_foreground.png`, `ic_banner*.png` with `/tmp/opencode/gen_icons2.py` (legacy rounded-square, round, adaptive foreground 76% centered; notification `>_` icons unchanged). Adaptive background stays black.
- Added explicit release signing config in `V2rayNG/app/build.gradle.kts` reading env `KEYSTORE_PATH`/`KEYSTORE_PASSWORD`/`KEY_ALIAS`/`KEY_PASSWORD`, enabling v1+v2+v3 signing; workflow now runs plain `./gradlew assemblePlaystoreRelease`.
- Version bumped to `1.0.1` (`versionCode = 2`); release tag `v1.0.1`.
- Release `v1.0.1` published (run `51601496971` SUCCESS, commit `05768ee`): https://github.com/terminal-rty/terminal-vpn/releases/tag/v1.0.1 . Verified downloaded arm64 APK: size 33,170,557 bytes, package `com.terminal.vpn` versionName 1.0.1, signed v2+v3 with same cert (`CN=Terminal`, SHA-256 `d12ab109...`). Note: v1 (JAR) signing still reported false by apksigner despite enableV1Signing=true (AGP skips v1 for minSdk 24); v2+v3 present. New icon in all mipmaps.

## Update — v1.0.2 (2026-12-24)
- User supplied new neon green shield `>_` artwork and asked for it as the app icon (launcher, round, adaptive, all sizes), plus UI smoothness fixes; networking code must stay unchanged.
- Regenerated all 15 launcher/round/adaptive foreground PNGs and both banner PNGs from `/tmp/opencode/new_icon.jpg` via `/tmp/opencode/gen_icons3.py` (straight-alpha extraction from black allows transparent adaptive foreground on black background; legacy rounded-square and round icons keep black backdrop; notification `>_` drawables untouched).
- Smoothness/bug fixes (UI only): replaced 60 fps infinite cursor transitions with lifecycle-aware 530 ms draw-phase blink (`Terminal.kt`, stops in background; hoisted rule text); removed per-row `IntrinsicSize.Min`/`fillMaxHeight` selection layout in `MainServerPager.kt` (drawBehind marker), remembered row style, stabilized row callbacks via `rememberUpdatedState`; stabilized `MainScreen` callbacks/padding, deferred pager page read into `GroupTabBar` so swipes don't recompose whole screen, keyed group effects by stable IDs, stabilized drawer navigation; `GroupTabItem` now watches only distinct server count; removed drawer logo white tint (transparent foreground works in both themes) and synced platform window background with in-app theme to avoid flash/glitch; `AppTheme` theme flow uses `collectAsStateWithLifecycle`.
- Version bumped to `versionCode = 3`, `versionName = "1.0.2"`.
- Validation: `Not run` — device/emulator checks for cursor blinking, scrolling, pager switching, theme/language switch, drawer icon, launcher icon (no Android device/emulator or Gradle/Android SDK in local environment; APK builds only via GitHub Actions). `:app:testPlaystoreDebugUnitTest`, `:app:compilePlaystoreDebugKotlin`, `:app:assemblePlaystoreDebug` also `Not run` locally for the same reason; CI workflow will compile/assemble `assemblePlaystoreRelease`.
- CI run `51658418459` failed at `:app:compilePlaystoreReleaseKotlin`: `ColorDrawable` import corrected to `android.graphics.drawable.ColorDrawable`; hoisted `MaterialTheme.typography.bodyLarge` out of `remember` calculation in `ServerListItem`; rerun dispatched.
- CI run `51659268617` (dispatch `v1.0.2`, commit `a86f7f5`) SUCCESS; GitHub Release `v1.0.2` published: https://github.com/terminal-rty/terminal-vpn/releases/tag/v1.0.2 (4 APKs + SHA256SUMS.txt). Downloaded and verified `Terminal-v1.0.2-arm64-v8a.apk`: 33,088,654 bytes, SHA-256 matches `SHA256SUMS.txt`, package `com.terminal.vpn`, versionName `1.0.2`, versionCode `4000003`, signed v2+v3 with same cert (`CN=Terminal`, SHA-256 `d12ab109...`); zip integrity OK. Networking source untouched.

## Update — Windows desktop client (v1.0.0, 2026-12-25)
- User requested a Windows version and chose a full v2rayN-style desktop client (Xray core, import/config/subscriptions, latency tests, system proxy, terminal theme, Persian/English, new shield icon, x64 installer via GitHub Actions).
- Ported upstream v2rayN v7.25.6 Desktop source (commit `1883178b5f1e222b6c6db2782e7a3d989b7cc18f`) into `Desktop/` (`v2rayN.Desktop`, `ServiceLib`, `ServiceLib.UdpTest`, `GlobalHotKeys`, `Directory.Build.props`, `Directory.Packages.props`, Vazir Code Hack + Noto Sans SC fonts).
- Branding: `Global.AppName = "Terminal"`, `AssemblyName = Terminal`, local data folder `%LOCALAPPDATA%\Terminal`, `TerminalAutoRun`, mutex `Terminal`, main window title/header, csproj icon/asset renames to `Terminal.ico/.png/.icns`, visible branding strings changed from v2rayN to Terminal across all `ResUI*.resx` locales. Generated `.ico`/`.png`/`.icns` from `/tmp/opencode/new_icon.jpg` via Pillow.
- Theme: generated `Assets/Themes/TerminalDark.axaml` and `TerminalLight.axaml` overriding all resolved Semi.Avalonia palette/theme keys (449 palette + 625/624 theme keys) and all corner-radius tokens to 0; merged via `App.axaml` ThemeDictionaries (Default/Dark -> dark, Light -> light). Theme picker restricted to FollowSystem/Dark/Light; legacy high-contrast values map to dark.
- Font/RTL: default font `avares://Terminal/Assets/Fonts#Vazir Code Hack`; `WindowBase`/`MessageBoxDialog` set `FlowDirection=RightToLeft` when UI language is `fa`; default language prefers `fa` on Persian OS, keeps `zh` on Chinese OS, otherwise `en`.
- Terminal UI: main header `>_ TERMINAL` with blinking `█` cursor and `[ CONNECTED ]`/`[ OFFLINE ]`; status bar connection state + `>` prompt + panel border; Profiles toolbar terminal panel + `>` prompt; ThemeSetting flyout terminal panel. Added `RunningStateChanged` event from `CoreManager` to update connection state in `StatusBarViewModel`.
- Upstream behavior changes: disabled v2rayN GUI self-update (`CoreInfoManager.IsCheckUpdateSupported(ECoreType.v2rayN) => false` and guard in `UpdateService.CheckUpdateGuiN`), removed promotion menu/handler, removed per-core website help items and added Terminal GitHub link (`menuTerminalGithub` added to default + fa resx and Designer). Core/geo updates for Xray/mihomo/sing-box remain available.
- Packaging: added `Desktop/LICENSE` (GPL-3.0), `Desktop/NOTICE.md`, `Desktop/FONT-LICENSES.md`, `.github/workflows/windows.yml` (windows-latest: .NET 10 self-contained win-x64 publish, core bundle pinned to `2dust/v2rayN-core-bin` commit `5c92230b526c3e4471afb0555501b4143b1a75da` SHA-256 `09da5f44...`, merge `bin/`, optional Authenticode signing via `WINDOWS_CERT_PFX_BASE64`/`WINDOWS_CERT_PASSWORD`, portable ZIP + Inno Setup installer `Desktop/installer/Terminal.iss`, `SHA256SUMS.txt`, release job). Version set to `1.0.0`; README updated bilingual.
- Local validation: `dotnet publish` for `win-x64` Release succeeded (0 errors; existing NU1903/NETSDK1188 warnings); simulated core merge layout verified (Terminal.exe + 31 core files in `bin/`; PDBs stripped). Windows runtime/GUI checks (`Not run` — Linux environment, no Windows/display; verified via Windows CI + artifact checks after dispatch).

### Windows CI and release verification (windows-v1.0.0)
- Initial push run `51775369896` failed before build due transient GitHub raw `503 Backend.max_conn reached` while downloading the pinned core bundle. Added download retries, a `github.com/.../raw/<pinned-commit>` fallback, and `GH_REPO` for the release job in commit `424b25d`.
- Push workflow run `51775517328` (commit `424b25d`) succeeded: .NET 10 `win-x64` publish, core merge, portable ZIP, Inno Setup installer, checksums, artifact upload.
- Manual dispatch run `51776073888` (`release_tag=windows-v1.0.0`) succeeded (build 4m0s + release 29s) and published https://github.com/terminal-rty/terminal-vpn/releases/tag/windows-v1.0.0.
- Verified downloaded release assets: `Terminal-1.0.0-windows-x64.zip` (140,313,499 bytes, SHA-256 `7d3bccdf63bc13d33525896d639c6f76022ae6ae5a208c41ab9cedf3ba72a980`), `Terminal-Setup-1.0.0-x64.exe` (93,662,741 bytes, SHA-256 `a484ca07b44ffa76e7125ef42f9e666f89ef18f036b28c3904d4ca2bb7f03f4e`), both matching `SHA256SUMS.txt`. Portable ZIP integrity OK, includes `Terminal.exe`, `LICENSE`, `NOTICE.md`, `FONT-LICENSES.md`, `bin/xray/xray.exe`, `bin/sing_box/sing-box.exe`, `bin/mihomo/mihomo.exe`, `bin/xray/wintun.dll`, geo data, `EnableLoopback.exe`; no PDBs. Installer is a valid PE (unsigned as expected).
- Windows runtime/GUI checks still `Not run` (no Windows host/display in this environment): verify installation, Persian RTL/English switching, themes, server import, latency/speed test, system proxy/TUN, and connection status on a Windows x64 machine.

## Update — Liquid Glass UI for Windows (v1.1.0, 2026-12-26)
- User asked to restyle the Windows desktop app in a Liquid Glass style. Reworked `TerminalDark.axaml` and `TerminalLight.axaml` from the green terminal palette to a cool glass palette: deep blue/violet dark background with mint/cyan accents and a light glass theme, rounded corner tokens for all Semi controls, glassy button/input/DataGrid/flyout/tooltip colors, and new `Glass*` brushes/shadows/glow gradients.
- Rewrote `GlobalStyles.axaml` with `glassPanel`, `glassHeader`, `glassBar`, `glassStatusBar`, `glassPill`, `glassFlyout`, `glassInset`, `glassInput`, and `glassAccent` surface styles; global `Window` now uses the layered glass gradient and `Vazirmatn` UI font.
- Updated `MainWindow.axaml` with layered radial glow orbs, floating rounded glass header (brand/cursor/status pill), glass menu toolbar, and glass content sheet while preserving every `x:Name`, binding, command, menu item, and layout. Restyled `StatusBarView.axaml`, `ProfilesView.axaml` (glass toolbar + pill search input + transparent DataGrid), `ThemeSettingView.axaml` glass flyout, and `App.axaml` DialogHost glass dialog surface with rounded corners and new shadow.
- Added bundled Vazirmatn Regular/Medium/SemiBold fonts (`Assets/Fonts`) with SIL OFL text in `Desktop/FONT-LICENSES.md` and `Desktop/NOTICE.md`; `AppBuilderExtension` default UI font switched to Vazirmatn, with Vazir Code Hack retained for terminal/brand elements. Android code and assets untouched.
- Version bumped to `1.1.0`; README and workflow release notes updated for Liquid Glass. Local validation: Release `win-x64` build and self-contained publish succeeded with 0 errors (existing NU1903/NETSDK1188 warnings only); published EXE contains Vazirmatn fonts and Glass theme resources. Windows runtime/GUI checks `Not run` (no Windows host/display in this environment).

### Windows CI and release verification (windows-v1.1.0)
- Commit `a2ed0ce` pushed; manual dispatch run `51920071480` (`release_tag=windows-v1.1.0`) succeeded (build 3m27s + release 48s) and published https://github.com/terminal-rty/terminal-vpn/releases/tag/windows-v1.1.0.
- Verified downloaded release assets: `Terminal-1.1.0-windows-x64.zip` (140,531,576 bytes, SHA-256 `5663980639b693a470ddbc22697e984424fb0f93e773d21698f69ed8ef7ec636`), `Terminal-Setup-1.1.0-x64.exe` (93,775,656 bytes, SHA-256 `6f24b4d2f728389a3e4648b603ef71dcd3f7e86a2725ddca65340a0a297c9308`), both matching `SHA256SUMS.txt`. Portable ZIP integrity OK, includes `Terminal.exe` (with Vazirmatn fonts and Glass theme resources), `LICENSE`, `NOTICE.md`, `FONT-LICENSES.md`, all Windows cores and geo data, no PDBs. Installer is a valid PE (unsigned as expected).
- Windows runtime/GUI checks `Not run` (no Windows host/display): verify glass layout/dark-light themes, Persian RTL/English switching, font rendering, server import, latency/speed tests, system proxy/TUN, and connection status on a Windows x64 machine.
