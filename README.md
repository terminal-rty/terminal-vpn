# Terminal VPN

<div dir="rtl">

# ترمینال VPN

یک کلاینت شخصی VPN و پروکسی برای اندروید با ظاهر ترمینال (فونت مونواسپیس، گوشه‌های تیز، خطوط اسکی‌مانند، نشانگر `>` و وضعیت `[ CONNECTED ]` / `[ OFFLINE ]`)، تم تیره (پس‌زمینه مشکی، متن سبز) و تم روشن (پس‌زمینه سفید، متن سبز)، رابط کاربری انگلیسی و فارسی (راست‌به‌چپ).

این برنامه بر پایه پروژه متن‌باز [v2rayNG](https://github.com/2dust/v2rayNG) نسخه ۲.۳.۱۵ ساخته شده و تحت مجوز GPL-3.0 منتشر می‌شود. هسته Xray-core، سرویس VPN اندروید، tun2socks / hev-socks5-tunnel، مسیریابی، DNS و تحلیل کانفیگ‌ها دست‌نخورده باقی مانده‌اند.

## دانلود

آخرین نسخه از بخش [Releases](https://github.com/terminal-rty/terminal-vpn/releases) قابل دانلود است:

- `Terminal-<tag>-arm64-v8a.apk` (پیشنهادی برای اکثر گوشی‌های امروزی)
- `Terminal-<tag>-armeabi-v7a.apk`
- `Terminal-<tag>-x86_64.apk`
- `Terminal-<tag>-universal.apk`
- `SHA256SUMS.txt` (برای بررسی سلامت فایل‌ها)

شناسه بسته (Package ID): `com.terminal.vpn`

## امکانات

- پروتکل‌ها: VMess، VLESS (شامل REALITY و XTLS)، Trojan، Shadowsocks، Hysteria2، WireGuard، SOCKS، HTTP
- انتقال‌ها: TCP، WebSocket، gRPC، HTTPUpgrade، XHTTP، mKCP
- امنیت: TLS، Fragment، Mux
- افزودن سرور از کلیپ‌بورد، بارکد QR، فایل، ورود دستی و اشتراک (Subscription) با به‌روزرسانی خودکار
- مدیریت سرورها: گروه‌بندی، جستجو، ویرایش، اشتراک‌گذاری، حذف، حذف تکراری‌ها و نامعتبر‌ها
- تست تاخیر TCP و Real Ping برای یک سرور یا همه سرورها و مرتب‌سازی بر اساس تاخیر
- اتصال / قطع اتصال، کاشی سریع (Quick Settings Tile)، نمایش زنده سرعت و مصرف ترافیک، گزارش‌ها (Logcat)
- پروکسی به تفکیک برنامه (Per-app proxy)، قوانین مسیریابی، دور زدن سایت‌های ایران و شبکه محلی (LAN)، DNS سفارشی، به‌روزرسانی فایل‌های Geo
- تم تیره و روشن، زبان فارسی (راست‌به‌چپ) و انگلیسی، فونت مونواسپیس وزیر کد (Vazir Code)
- آیکون و نام جدید «Terminal»

## ساخت

ساخت APK فقط از طریق GitHub Actions انجام می‌شود (فایل `.github/workflows/build.yml`). این گردش‌کار:

1. کتابخانه‌های بومی `libhevtun` و `libv2ray.aar` را آماده می‌کند.
2. نسخه `assemblePlaystoreRelease` را با کلید امضای ذخیره‌شده در GitHub Secrets امضا می‌کند.
3. چهار APK (بر اساس معماری) را به‌عنوان خروجی ذخیره می‌کند.
4. با اجرای دستی گردش‌کار و وارد کردن `release_tag`، فایل‌ها را در GitHub Releases منتشر می‌کند.

کلید امضا، رمزها و توکن‌ها هرگز در مخزن ذخیره نمی‌شوند.

## مجوز و اعتبارها

- کد پایه: [v2rayNG](https://github.com/2dust/v2rayNG) اثر 2dust و مشارکت‌کنندگان، مجوز [GPL-3.0](LICENSE)
- هسته: [Xray-core](https://github.com/XTLS/Xray-core)
- تونل: [hev-socks5-tunnel](https://github.com/heiher/hev-socks5-tunnel)
- فونت: [Vazir Code](https://github.com/rastikerdar/vazir-code-font) اثر صابر راستی‌کردار (مجوز در `licenses/VAZIR_CODE_LICENSE.txt`)

</div>

---

# Terminal VPN (English)

A personal Android VPN/proxy client with a terminal look: monospace font, sharp corners, ASCII-like rules, `>` prompts, `[ CONNECTED ]` / `[ OFFLINE ]` status, blinking cursor, dark theme (black background, green text) and light theme (white background, green text), with English and Persian (RTL) UI.

Built on [v2rayNG](https://github.com/2dust/v2rayNG) v2.3.15 (GPL-3.0). Xray-core, Android `VpnService`, tun2socks / hev-socks5-tunnel, routing, DNS, and config parsing are preserved.

## Download

Grab the latest release from [Releases](https://github.com/terminal-rty/terminal-vpn/releases):

- `Terminal-<tag>-arm64-v8a.apk` (recommended for most modern phones)
- `Terminal-<tag>-armeabi-v7a.apk`
- `Terminal-<tag>-x86_64.apk`
- `Terminal-<tag>-universal.apk`
- `SHA256SUMS.txt`

Package ID: `com.terminal.vpn`

## Features

- Protocols: VMess, VLESS (with REALITY and XTLS), Trojan, Shadowsocks, Hysteria2, WireGuard, SOCKS, HTTP
- Transports: TCP, WebSocket, gRPC, HTTPUpgrade, XHTTP, mKCP
- TLS, Fragment, Mux
- Import via clipboard, QR code, file, manual entry, and subscriptions with auto-update
- Server management: groups, search, edit, share, delete, remove duplicates/invalid
- TCP delay and Real Ping tests for one or all servers, sort by delay
- Connect/disconnect, Quick Settings tile, live speed and traffic counters, logs (Logcat)
- Per-app proxy, routing rules, bypass Iran sites and LAN, custom DNS, geo file updates
- Dark and light themes, Persian (RTL) and English, Vazir Code monospace font
- New "Terminal" name and icon

## Build

APKs are built only on GitHub Actions (`.github/workflows/build.yml`). The workflow:

1. Prepares the native `libhevtun` and `libv2ray.aar` libraries.
2. Builds and signs `assemblePlaystoreRelease` using the keystore stored in GitHub Secrets.
3. Uploads the four ABI APKs as artifacts.
4. When run manually with a `release_tag` input, publishes the APKs and `SHA256SUMS.txt` to GitHub Releases.

Signing keys, passwords, and tokens are never committed to the repository.

## License and credits

- Based on [v2rayNG](https://github.com/2dust/v2rayNG) by 2dust and contributors, licensed under [GPL-3.0](LICENSE)
- Core: [Xray-core](https://github.com/XTLS/Xray-core)
- Tunnel: [hev-socks5-tunnel](https://github.com/heiher/hev-socks5-tunnel)
- Font: [Vazir Code](https://github.com/rastikerdar/vazir-code-font) by Saber Rastikerdar (license in `licenses/VAZIR_CODE_LICENSE.txt`)
