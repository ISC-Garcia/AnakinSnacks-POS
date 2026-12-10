@echo off
setlocal
set "ROOT=%~dp0"
set "PROJECT=%ROOT%AnastaciosSnacks"
set "OUT=%ROOT%salida\%RANDOM%-%RANDOM%"
set "INPUT=%OUT%\paquete"
set "CLASSES=%OUT%\clases"
set "APP_VERSION=1.0.0"
set "BIN="
if defined JAVA_HOME set "BIN=%JAVA_HOME%\bin\"

if not "%~1"=="" if /i not "%~1"=="msi" (
    echo Uso: %~nx0 [msi]
    exit /b 1
)

"%BIN%javac.exe" -version >nul 2>&1
if errorlevel 1 (
    echo Configura JAVA_HOME o PATH con el JDK 23.
    exit /b 1
)
"%BIN%jpackage.exe" --version >nul 2>&1
if errorlevel 1 (
    echo No se encontro jpackage en el JDK.
    exit /b 1
)
if exist "%OUT%\" exit /b 1
mkdir "%INPUT%\lib" "%CLASSES%" || exit /b 1

echo Compilando AnakinSnacks...
powershell.exe -NoProfile -Command "$ErrorActionPreference='Stop'; $quote=[char]34; $sources=Get-ChildItem -LiteralPath (Join-Path $env:PROJECT 'src') -Filter '*.java' -File -Recurse | ForEach-Object { $quote + $_.FullName.Replace([char]92,[char]47) + $quote }; [IO.File]::WriteAllLines((Join-Path $env:OUT 'fuentes.txt'), [string[]]$sources)"
if errorlevel 1 exit /b 1
"%BIN%javac.exe" --release 23 -proc:none -encoding UTF-8 -cp "%PROJECT%\lib\*" -d "%CLASSES%" @"%OUT%\fuentes.txt"
if errorlevel 1 exit /b 1

robocopy "%PROJECT%\src" "%CLASSES%" /E /XF *.java *.form /NJH /NJS /NFL /NDL /NP >nul
if errorlevel 8 exit /b 1
copy /y "%PROJECT%\lib\*.jar" "%INPUT%\lib\" >nul
if errorlevel 1 exit /b 1

powershell.exe -NoProfile -Command "$ErrorActionPreference='Stop'; $lines=@('Manifest-Version: 1.0','Main-Class: View.MainAnastaciosSnacks','Class-Path: '); $lines+=Get-ChildItem -LiteralPath (Join-Path $env:INPUT 'lib') -Filter '*.jar' -File | Sort-Object Name | ForEach-Object { '  lib/'+$_.Name }; $lines+=''; [IO.File]::WriteAllLines((Join-Path $env:OUT 'manifest.mf'), [string[]]$lines)"
if errorlevel 1 exit /b 1
"%BIN%jar.exe" --create --file "%INPUT%\AnakinSnacks.jar" --manifest "%OUT%\manifest.mf" -C "%CLASSES%" .
if errorlevel 1 exit /b 1

"%BIN%jpackage.exe" --type app-image --name AnakinSnacks --app-version "%APP_VERSION%" ^
    --input "%INPUT%" --main-jar AnakinSnacks.jar ^
    --add-modules java.se,jdk.crypto.ec,jdk.localedata,jdk.unsupported --dest "%OUT%"
if errorlevel 1 exit /b 1
echo Ejecutable: "%OUT%\AnakinSnacks\AnakinSnacks.exe"
echo Para configurar el programa instalado, copia AnastaciosSnacks\.env.example a
echo "%LOCALAPPDATA%\AnakinSnacks\.env" y ajusta los valores de MySQL.

if /i not "%~1"=="msi" exit /b 0
"%BIN%jpackage.exe" --type msi --name AnakinSnacks --app-version "%APP_VERSION%" ^
    --app-image "%OUT%\AnakinSnacks" --win-per-user-install --win-dir-chooser ^
    --win-menu --win-shortcut --win-upgrade-uuid "2f36a8b7-1c8d-420b-832d-3283d1447f15" --dest "%OUT%"
if errorlevel 1 (
    echo No se pudo generar el MSI. Verifica que WiX este disponible para jpackage.
    exit /b 1
)
echo Instalador: "%OUT%\AnakinSnacks-%APP_VERSION%.msi"
exit /b 0
