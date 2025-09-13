@echo off
title SWAYAM Verifier Pro - Professional Edition
color 0B
echo.
echo        ╔════════════════════════════════════════════════════════════╗
echo        ║                 SWAYAM VERIFIER PRO v2.0                  ║
echo        ║              Professional Batch Processing                 ║
echo        ║                   © 2025 MASTER BADRISH                   ║
echo        ╚════════════════════════════════════════════════════════════╝
echo.
echo   🚀 Features:
echo   ✓ Process up to 100 certificates at once
echo   ✓ Modern professional UI design
echo   ✓ Clear Pass/Fail results with student names
echo   ✓ Export results to file
echo   ✓ Real-time processing progress
echo   ✓ DSA implementation showcase
echo.
echo   📊 Requirements:
echo   ✓ Java 8 or higher
echo   ✓ PDF certificate files
echo.

echo [1/4] Checking Java installation...
java -version >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ Java not found! Installing Java is required.
    echo   📥 Download from: https://adoptium.net/
    echo   🔄 Please install Java and run this script again.
    pause
    exit /b 1
)
echo   ✅ Java installation verified

echo.
echo [2/4] Checking application files...
if not exist "SwayamVerifierPro.java" (
    echo   ❌ SwayamVerifierPro.java not found!
    pause
    exit /b 1
)

echo.
echo [3/4] Compiling enhanced application...
javac -cp . SwayamVerifierPro.java
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ Compilation failed! Check for errors above.
    pause
    exit /b 1
)
echo   ✅ Compilation successful

echo.
echo [4/4] Creating portable executable...
echo   🔧 Generating JAR file for EXE conversion...

REM Create manifest file
echo Main-Class: SwayamVerifierPro > manifest.txt
echo.

REM Create JAR file
jar cfm SwayamVerifierPro.jar manifest.txt *.class
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ JAR creation failed!
    pause
    exit /b 1
)

echo   ✅ JAR file created: SwayamVerifierPro.jar
echo   💡 You can now convert this JAR to EXE using launch4j or jpackage

echo.
echo   🎯 Starting SWAYAM Certificate Verifier Pro...
echo   📱 Professional UI loading...
echo.

java SwayamVerifierPro

REM Cleanup
del manifest.txt >nul 2>&1

echo.
echo   ✨ Session completed!
echo   📊 Check the exported results if you processed certificates.
echo.
pause
