# Terminal VPN

<div dir="rtl">

# ترمینال VPN

یک کلاینت شخصی VPN و پروکسی برای اندروید و ویندوز؛ هر دو نسخه با طراحی شیشه‌ای ترمینال (Terminal Glass): پنل‌ها و نوارهای شیشه‌ای نیمه‌شفاف، گوشه‌های گرد، حاشیه‌های ملایم و سایه‌های نرم؛ تم تیرهٔ سبز/مشکی کم‌حال (پس‌زمینهٔ نزدیک به مشکی با لهجه‌های سبز مات) و تم روشن سبز ملایم؛ همراه با نشانگر `>` و وضعیت `[ CONNECTED ]` / `[ OFFLINE ]`، فونت وزیرمتن برای رابط کاربری و فونت وزیر کد برای بخش ترمینال، و رابط کاربری انگلیسی و فارسی (راست‌به‌چپ).

نسخه اندروید بر پایه پروژه متن‌باز [v2rayNG](https://github.com/2dust/v2rayNG) نسخه ۲.۳.۱۵ و نسخه ویندوز بر پایه [v2rayN](https://github.com/2dust/v2rayN) دسکتاپ نسخه ۷.۲۵.۶ ساخته شده و هر دو تحت مجوز GPL-3.0 منتشر می‌شوند. هسته Xray-core، سرویس VPN اندروید، tun2socks / hev-socks5-tunnel، مسیریابی، DNS و تحلیل کانفیگ‌ها دست‌نخورده باقی مانده‌اند.

## دانلود

### اندروید
آخرین نسخه اندروید: [v1.0.4](https://github.com/terminal-rty/terminal-vpn/releases/tag/v1.0.4)

- `Terminal-v1.0.4-arm64-v8a.apk` (پیشنهادی برای اکثر گوشی‌های امروزی)
- `Terminal-v1.0.4-armeabi-v7a.apk`
- `Terminal-v1.0.4-x86_64.apk`
- `Terminal-v1.0.4-universal.apk`
- `SHA256SUMS.txt` (برای بررسی سلامت فایل‌ها)

شناسه بسته (Package ID): `com.terminal.vpn`

### ویندوز (۶۴ بیتی)
نسخه ویندوز: [windows-v1.2.0](https://github.com/terminal-rty/terminal-vpn/releases/tag/windows-v1.2.0)

- `Terminal-Setup-1.2.0-x64.exe` — نصب‌کننده ویندوز (پیشنهادی)
- `Terminal-1.2.0-windows-x64.zip` — نسخه پرتابل (استخراج و اجرای `Terminal.exe`)
- `SHA256SUMS.txt` (برای بررسی سلامت فایل‌ها)

> فایل‌های ویندوز در حال حاضر امضای دیجیتال (Authenticode) ندارند؛ بنابراین ویندوز ممکن است هشدار SmartScreen نشان دهد. برای اجرا روی `More info` و سپس `Run anyway` بزنید. اگر کلید امضا موجود باشد، با تنظیم Secrets در GitHub Actions به‌صورت خودکار امضا می‌شوند.

## ویندوز

- کلاینت کامل دسکتاپ شبیه v2rayN با هسته‌های Xray-core، sing-box و mihomo (Clash Meta)
- افزودن سرور از کلیپ‌بورد، بارکد QR یا تصویر، ورود دستی، وارد کردن کانفیگ و اشتراک (Subscription) با به‌روزرسانی خودکار
- تست تأخیر TCP/Real Ping و سرعت برای یک یا همه سرورها، مرتب‌سازی، گروه‌بندی و مدیریت سرورها
- پروکسی سیستم ویندوز، حالت TUN، مسیریابی، DNS، به‌روزرسانی فایل‌های Geo و هات‌کی جهانی
- طراحی شیشه‌ای ترمینال با پنل‌ها و نوارهای شیشه‌ای نیمه‌شفاف، گوشه‌های گرد و سایه‌های نرم؛ تم تیرهٔ سبز/مشکی کم‌حال و تم روشن سبز ملایم
- فونت وزیرمتن برای رابط کاربری و فونت وزیر کد برای بخش ترمینال، نشانگر چشمک‌زن و وضعیت `[ CONNECTED ]` / `[ OFFLINE ]`
- رابط فارسی (راست‌به‌چپ) و انگلیسی: از دکمه سه‌نقطه کنار نوار ابزار، بخش تنظیمات تم/فونت/زبان را باز کنید؛ پس از تغییر زبان، برنامه را دوباره اجرا کنید.
- محل داده‌ها: کنار فایل اجرایی (نسخه پرتابل)، یا در `%LOCALAPPDATA%\Terminal` وقتی پوشه نصب قابل نوشتن نباشد (نصب در Program Files).

## امکانات اندروید

- پروتکل‌ها: VMess، VLESS (شامل REALITY و XTLS)، Trojan، Shadowsocks، Hysteria2، WireGuard، SOCKS، HTTP
- انتقال‌ها: TCP، WebSocket، gRPC، HTTPUpgrade، XHTTP، mKCP
- امنیت: TLS، Fragment، Mux
- افزودن سرور از کلیپ‌بورد، بارکد QR، فایل، ورود دستی و اشتراک (Subscription) با به‌روزرسانی خودکار
- مدیریت سرورها: گروه‌بندی، جستجو، ویرایش، اشتراک‌گذاری، حذف، حذف تکراری‌ها و نامعتبر‌ها
- تست تاخیر TCP و Real Ping برای یک سرور یا همه سرورها و مرتب‌سازی بر اساس تاخیر
- اتصال / قطع اتصال، کاشی سریع (Quick Settings Tile)، نمایش زنده سرعت و مصرف ترافیک، گزارش‌ها (Logcat)
- پروکسی به تفکیک برنامه (Per-app proxy)، قوانین مسیریابی، دور زدن سایت‌های ایران و شبکه محلی (LAN)، DNS سفارشی، به‌روزرسانی فایل‌های Geo
- طراحی شیشه‌ای ترمینال با پنل‌ها و نوارهای شیشه‌ای نیمه‌شفاف، گوشه‌های گرد، حاشیه‌های ملایم و سایه‌های نرم؛ تم تیرهٔ سبز/مشکی کم‌حال و تم روشن سبز ملایم
- فونت وزیرمتن برای رابط کاربری و فونت وزیر کد برای بخش ترمینال؛ زبان فارسی (راست‌به‌چپ) و انگلیسی
- آیکون و نام جدید «Terminal»

## ساخت

- **اندروید:** فایل `.github/workflows/build.yml` — آماده‌سازی `libhevtun` و `libv2ray.aar`، ساخت و امضای `assemblePlaystoreRelease`، آپلود چهار APK و انتشار در GitHub Releases با ورودی `release_tag`.
- **ویندوز:** فایل `.github/workflows/windows.yml` — نصب .NET 10، انتشار self-contained برای `win-x64`، دانلود و بررسی SHA-256 بسته هسته‌های ویندوز از `2dust/v2rayN-core-bin` (نسخه ثابت `5c92230`)، ساخت فایل ZIP پرتابل و نصب‌کننده Inno Setup، تولید `SHA256SUMS.txt` و انتشار در GitHub Releases با ورودی `release_tag`.
- امضای اختیاری ویندوز با Secrets های `WINDOWS_CERT_PFX_BASE64` و `WINDOWS_CERT_PASSWORD` انجام می‌شود؛ در صورت نبودن آن‌ها خروجی‌ها بدون امضا ساخته می‌شوند.

کلید امضا، رمزها و توکن‌ها هرگز در مخزن ذخیره نمی‌شوند.

## مجوز و اعتبارها

- کد پایه اندروید: [v2rayNG](https://github.com/2dust/v2rayNG) اثر 2dust و مشارکت‌کنندگان، مجوز [GPL-3.0](LICENSE)
- کد پایه ویندوز: [v2rayN](https://github.com/2dust/v2rayN) نسخه ۷.۲۵.۶ اثر 2dust و مشارکت‌کنندگان، مجوز [GPL-3.0](Desktop/LICENSE)
- هسته‌ها: [Xray-core](https://github.com/XTLS/Xray-core)، [sing-box](https://github.com/SagerNet/sing-box)، [mihomo](https://github.com/MetaCubeX/mihomo)
- کتابخانه‌ها و جزئیات ویندوز: [Desktop/NOTICE.md](Desktop/NOTICE.md)
- تونل: [hev-socks5-tunnel](https://github.com/heiher/hev-socks5-tunnel)
- فونت‌ها: [Vazirmatn](https://github.com/rastikerdar/vazirmatn) و [Vazir Code](https://github.com/rastikerdar/vazir-code-font) اثر صابر راستی‌کردار (مجوزها در `licenses/VAZIRMATN_LICENSE.txt`، `licenses/VAZIR_CODE_LICENSE.txt` و `Desktop/FONT-LICENSES.md`)

</div>

---

# Terminal VPN (English)

A personal Android and Windows VPN/proxy client: both platforms use a muted Terminal Glass design (translucent frosted panels and bars, rounded corners, soft borders and shadows; a near-black dark theme with muted green accents and a soft green-tinted light theme), with `>` prompts, `[ CONNECTED ]` / `[ OFFLINE ]` status, Vazirmatn UI typography, Vazir Code for terminal elements, and English and Persian (RTL) UI.

The Android app is built on [v2rayNG](https://github.com/2dust/v2rayNG) v2.3.15 and the Windows desktop client is built on [v2rayN](https://github.com/2dust/v2rayN) Desktop v7.25.6; both are released under GPL-3.0. Xray-core, Android `VpnService`, tun2socks / hev-socks5-tunnel, routing, DNS, and config parsing are preserved.

## Download

### Android
Latest Android release: [v1.0.4](https://github.com/terminal-rty/terminal-vpn/releases/tag/v1.0.4)

- `Terminal-v1.0.4-arm64-v8a.apk` (recommended for most modern phones)
- `Terminal-v1.0.4-armeabi-v7a.apk`
- `Terminal-v1.0.4-x86_64.apk`
- `Terminal-v1.0.4-universal.apk`
- `SHA256SUMS.txt`

Package ID: `com.terminal.vpn`

### Windows (64-bit)
Windows release: [windows-v1.2.0](https://github.com/terminal-rty/terminal-vpn/releases/tag/windows-v1.2.0)

- `Terminal-Setup-1.2.0-x64.exe` — Windows installer (recommended)
- `Terminal-1.2.0-windows-x64.zip` — portable build (extract and run `Terminal.exe`)
- `SHA256SUMS.txt`

> The Windows executables are currently unsigned (no Authenticode certificate), so SmartScreen may warn you. Click `More info` then `Run anyway`. If a signing certificate is added through the optional GitHub Actions secrets, builds are signed automatically.

## Windows

- Full desktop client modeled on v2rayN with Xray-core, sing-box, and mihomo (Clash Meta) cores
- Import servers from clipboard, QR code, or image; manual entry; import configs and subscriptions with auto-update
- TCP/Real Ping and speed tests for one or all servers, sorting, grouping, and server management
- Windows system proxy, TUN mode, routing, DNS, geo file updates, and global hotkeys
- Terminal Glass design with translucent frosted panels and bars, rounded corners, soft shadows; muted green/black dark theme and soft green light theme
- Vazirmatn UI font with Vazir Code for terminal elements, blinking cursor, and `[ CONNECTED ]` / `[ OFFLINE ]` status
- English and Persian (RTL) UI: open the settings menu (three-dot button next to the toolbar) to change theme/font/language. Restart the app after changing the language.
- Data location: next to the executable for the portable build, or `%LOCALAPPDATA%\Terminal` when the install folder is not writable (Program Files installation).

## Android features

- Protocols: VMess, VLESS (with REALITY and XTLS), Trojan, Shadowsocks, Hysteria2, WireGuard, SOCKS, HTTP
- Transports: TCP, WebSocket, gRPC, HTTPUpgrade, XHTTP, mKCP
- TLS, Fragment, Mux
- Import via clipboard, QR code, file, manual entry, and subscriptions with auto-update
- Server management: groups, search, edit, share, delete, remove duplicates/invalid
- TCP delay and Real Ping tests for one or all servers, sort by delay
- Connect/disconnect, Quick Settings tile, live speed and traffic counters, logs (Logcat)
- Per-app proxy, routing rules, bypass Iran sites and LAN, custom DNS, geo file updates
- Terminal Glass design with translucent frosted panels and bars, rounded corners, soft borders and shadows; near-black dark theme with muted green accents and a soft green-tinted light theme
- Vazirmatn UI typography with Vazir Code for terminal elements; Persian (RTL) and English
- New "Terminal" name and icon

## Build

- **Android:** `.github/workflows/build.yml` prepares `libhevtun` and `libv2ray.aar`, builds and signs `assemblePlaystoreRelease`, uploads the four ABI APKs, and publishes them to GitHub Releases when run manually with `release_tag`.
- **Windows:** `.github/workflows/windows.yml` sets up .NET 10, publishes a self-contained `win-x64` build, downloads and SHA-256 verifies the Windows core bundle from `2dust/v2rayN-core-bin` (pinned commit `5c92230`), builds the portable ZIP and Inno Setup installer, writes `SHA256SUMS.txt`, and publishes to GitHub Releases when run manually with `release_tag`.
- Optional Windows Authenticode signing uses the `WINDOWS_CERT_PFX_BASE64` and `WINDOWS_CERT_PASSWORD` GitHub Actions secrets; without them, artifacts are built unsigned.

Signing keys, passwords, and tokens are never committed to the repository.

## License and credits

- Android base: [v2rayNG](https://github.com/2dust/v2rayNG) by 2dust and contributors, licensed under [GPL-3.0](LICENSE)
- Windows base: [v2rayN](https://github.com/2dust/v2rayN) v7.25.6 by 2dust and contributors, licensed under [GPL-3.0](Desktop/LICENSE)
- Cores: [Xray-core](https://github.com/XTLS/Xray-core), [sing-box](https://github.com/SagerNet/sing-box), [mihomo](https://github.com/MetaCubeX/mihomo)
- Windows libraries and notices: [Desktop/NOTICE.md](Desktop/NOTICE.md)
- Tunnel: [hev-socks5-tunnel](https://github.com/heiher/hev-socks5-tunnel)
- Fonts: [Vazirmatn](https://github.com/rastikerdar/vazirmatn) and [Vazir Code](https://github.com/rastikerdar/vazir-code-font) by Saber Rastikerdar (licenses in `licenses/VAZIRMATN_LICENSE.txt`, `licenses/VAZIR_CODE_LICENSE.txt` and `Desktop/FONT-LICENSES.md`)
