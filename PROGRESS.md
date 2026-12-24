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
- [ ] **Phase 2 — Get the source**: install `git` locally; download v2rayNG v2.3.15 + submodules at their pinned commits; init local git repo; create/connect GitHub repo (user creates empty repo + provides fine-grained PAT scoped to that repo only); push `master`.
- [ ] **Phase 3 — First unchanged APK build on GitHub**: add a secret-free workflow that runs the upstream build (hevtun compile, libv2ray.aar download, `assembleDebug` or debug-signed release) and uploads an `arm64-v8a` APK artifact; user downloads artifact from Actions and installs it.
- [ ] **Phase 4 — New UI + branding**:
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

## Current status
- Phase 1 complete.
- Phase 2 in progress:
  - Installed `git` 2.53.0 and `gh` 2.46.0 via apt.
  - Downloaded v2rayNG `2.3.15` (commit `57907cf354d9769200ed4717b4430d605abe0952`) with submodules (`AndroidLibXrayLite` @ 2ffe5f7, `hev-socks5-tunnel` @ c5584fe and nested submodules) into `/tmp/opencode/v2rayNG`, copied source to `/root/projects/termvpn` (removed nested `.git`), initialized local git repo on `master`, commit `83c8c34` "Import v2rayNG 2.3.15 source".
  - Source has `AGENTS.md` rules (Compose/Material3 app, Kotlin, flavors fdroid/playstore, debug/release).
  - GitHub not authenticated yet. Waiting for user to run in their Ubuntu terminal:
    `gh auth login -h github.com -p https -w -s repo,workflow`
  - After login: `gh repo create termvpn --private --source=. --remote=origin --push` (or similar), then add CI workflow and trigger first build.
