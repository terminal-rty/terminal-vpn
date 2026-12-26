# Terminal for Windows — Notices and Third-Party Licenses

Terminal for Windows is based on **v2rayN v7.25.6** (commit `1883178b5f1e222b6c6db2782e7a3d989b7cc18f`)
by 2dust and contributors: https://github.com/2dust/v2rayN

The upstream v2rayN Desktop source code is licensed under the **GNU General Public License v3.0**
(see `LICENSE`). Terminal modifications and packaging are distributed under the same license.
Source code is available at https://github.com/terminal-rty/terminal-vpn

## Bundled libraries and assets

- **Semi.Avalonia** — MIT License — https://github.com/irihi-tech/Semi.Avalonia
- **AvaloniaUI** — MIT License — https://github.com/AvaloniaUI/Avalonia
- **GlobalHotKeys** — WTFPL — see `GlobalHotKeys/LICENSE`
- **Vazir Code Hack** font — Vazir Code font by Saber Rastikerdar (https://github.com/rastikerdar/vazir-code-font) with Hack glyphs (https://github.com/source-foundry/Hack); full notices in `FONT-LICENSES.md`.
- **Vazirmatn** font — SIL Open Font License 1.1; full license in `FONT-LICENSES.md`.
- **Noto Sans SC** font — SIL Open Font License 1.1; full license in `FONT-LICENSES.md`.
- **Terminal shield `>_` artwork** — Terminal project icon supplied for this project.

## Downloaded core bundle

The Windows core bundle is downloaded during the build from the upstream
`2dust/v2rayN-core-bin` repository and includes:

- **Xray-core** — MPL-2.0 — https://github.com/XTLS/Xray-core
- **sing-box** — GPL-3.0 — https://github.com/SagerNet/sing-box
- **mihomo (Clash.Meta)** — GPL-3.0 — https://github.com/MetaCubeX/mihomo
- **wintun** — GPL-2.0 with wireguard-windows license — https://www.wintun.net/
- GeoIP/GeoSite data, routing rule sets and `EnableLoopback.exe`

These components are unmodified upstream binaries.
