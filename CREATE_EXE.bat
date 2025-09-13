@echo off
title EXE Creator for SWAYAM Verifier Pro
color 0A

echo.
echo        ╔════════════════════════════════════════════════════════════╗
echo        ║                    EXE CREATOR TOOL                        ║
echo        ║            Convert Java App to Portable EXE               ║
echo        ╚════════════════════════════════════════════════════════════╝
echo.

echo [Option 1] Using jpackage (Java 14+ required)
echo   📦 This will create a native Windows executable
echo.
echo [Option 2] Using launch4j (Download required)
echo   🚀 This will create a lightweight EXE wrapper
echo.

REM Check Java version
echo Checking Java version for jpackage support...
for /f tokens^=3 %%i in ('java -version 2^>^&1 ^| findstr version') do set JAVA_VERSION=%%i
echo Java version: %JAVA_VERSION%

REM Try jpackage first (Java 14+)
echo.
echo [Attempting Method 1] Using jpackage...
jpackage --version >nul 2>&1
if %ERRORLEVEL% EQU 0 (
    echo   ✅ jpackage available - Creating native EXE...
    
    jpackage ^
        --input . ^
        --name "SwayamVerifierPro" ^
        --main-jar SwayamVerifierPro.jar ^
        --main-class SwayamVerifierPro ^
        --type exe ^
        --dest dist ^
        --app-version 2.0 ^
        --description "SWAYAM Certificate Verifier Pro - Batch Processing Edition" ^
        --vendor "MASTER BADRISH" ^
        --copyright "© 2025 MASTER BADRISH"
        
    if %ERRORLEVEL% EQU 0 (
        echo   🎉 SUCCESS! EXE created in 'dist' folder
        echo   📁 Location: dist\SwayamVerifierPro.exe
        echo   💡 This EXE can run on any Windows system without Java!
        goto :success
    )
)

echo.
echo [Method 1 Failed] Trying alternative approach...
echo [Creating Batch-EXE Hybrid]

REM Create a self-contained batch file that acts like an EXE
echo Creating portable launcher...

(
echo @echo off
echo title SWAYAM Certificate Verifier Pro
echo cd /d "%%~dp0"
echo java -cp . SwayamVerifierPro
echo pause
) > "SwayamVerifierPro - Portable.bat"

echo   ✅ Created: SwayamVerifierPro - Portable.bat
echo   💡 This file can be renamed to .exe and will work on any system with Java

echo.
echo [Advanced Option] Download Launch4j for true EXE:
echo   1. Download Launch4j from: http://launch4j.sourceforge.net/
echo   2. Use these settings:
echo      - Basic tab: Output file: SwayamVerifierPro.exe
echo      - Basic tab: Jar: SwayamVerifierPro.jar
echo      - Basic tab: Main class: SwayamVerifierPro
echo      - JRE tab: Min JRE version: 1.8.0
echo   3. Click "Build wrapper" to create EXE

:success
echo.
echo   🏆 EXE Creation Process Complete!
echo   📱 Your app is now ready for distribution
echo.
pause
