; Terminal for Windows installer (Inno Setup 6)
; Unsigned unless WINDOWS_CERT_PFX_BASE64 / WINDOWS_CERT_PASSWORD secrets are configured in CI.

#define AppName GetEnv("TERMINAL_APP_NAME")
#define AppVersion GetEnv("TERMINAL_VERSION")
#define SourceDir GetEnv("TERMINAL_PUBLISH_DIR")
#define OutputDir GetEnv("TERMINAL_OUTPUT_DIR")
#define IconFile GetEnv("TERMINAL_ICON")
#define LicenseFile GetEnv("TERMINAL_LICENSE")

[Setup]
AppId={{B8E2C4A8-7D66-4B6D-9E2B-5D2D3E5A71C4}
AppName={#AppName}
AppVersion={#AppVersion}
AppVerName={#AppName} {#AppVersion}
AppPublisher=Terminal
AppPublisherURL=https://github.com/terminal-rty/terminal-vpn
AppSupportURL=https://github.com/terminal-rty/terminal-vpn/issues
DefaultDirName={autopf}\Terminal
DefaultGroupName=Terminal
DisableProgramGroupPage=yes
OutputDir={#OutputDir}
OutputBaseFilename=Terminal-Setup-{#AppVersion}-x64
Compression=lzma2/ultra64
SolidCompression=yes
WizardStyle=modern
ArchitecturesAllowed=x64compatible
ArchitecturesInstallIn64BitMode=x64compatible
PrivilegesRequired=admin
SetupIconFile={#IconFile}
LicenseFile={#LicenseFile}
UninstallDisplayIcon={app}\Terminal.exe
UninstallDisplayName={#AppName} {#AppVersion}
CloseApplications=yes

[Languages]
Name: "english"; MessagesFile: "compiler:Default.isl"

[Tasks]
Name: "desktopicon"; Description: "Create a desktop shortcut"; GroupDescription: "Additional icons:"; Flags: unchecked

[Files]
Source: "{#SourceDir}\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs createallsubdirs

[Icons]
Name: "{autoprograms}\Terminal"; Filename: "{app}\Terminal.exe"; WorkingDir: "{app}"
Name: "{autodesktop}\Terminal"; Filename: "{app}\Terminal.exe"; WorkingDir: "{app}"; Tasks: desktopicon

[Run]
Filename: "{app}\Terminal.exe"; Description: "Launch Terminal"; Flags: nowait postinstall skipifsilent
