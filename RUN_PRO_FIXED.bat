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
echo   🚀 Enhanced Features:
echo   ✓ Process up to 100 certificates at once
echo   ✓ Modern professional UI design  
echo   ✓ Clear GENUINE/FAKE verdicts with student names
echo   ✓ Export detailed results to file
echo   ✓ Real-time batch processing progress
echo   ✓ Advanced DSA implementation showcase
echo.

echo [1/4] Checking Java installation...
java -version >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ Java not found! Please install Java first.
    echo   📥 Download from: https://adoptium.net/
    pause
    exit /b 1
)
echo   ✅ Java installation verified

echo.
echo [2/4] Compiling professional version...
javac SwayamVerifierProFixed.java
if %ERRORLEVEL% NEQ 0 (
    echo   ❌ Compilation failed! Check for errors above.
    pause
    exit /b 1
)
echo   ✅ Compilation successful

echo.
echo [3/4] Creating portable JAR file...
echo Main-Class: SwayamVerifierProFixed > manifest.txt
jar cfm SwayamVerifierPro.jar manifest.txt SwayamVerifierProFixed.class
if %ERRORLEVEL% NEQ 0 (
    echo   ⚠️ JAR creation failed (optional step)
) else (
    echo   ✅ JAR file created: SwayamVerifierPro.jar
)

echo.
echo [4/4] 🎯 Starting Professional SWAYAM Certificate Verifier...
echo   💼 Loading modern UI with batch processing capabilities...
echo   📊 Ready to process up to 100 certificates simultaneously...
echo.

java SwayamVerifierProFixed

REM Cleanup
del manifest.txt >nul 2>&1

echo.
echo   ✨ Professional session completed!
echo   📋 Check exported results for detailed analysis.
echo.
pause
