@echo off
setlocal
cd /d "%~dp0"
where gradle >nul 2>nul
if errorlevel 1 (
  echo ERROR: Gradle 8.7 is not installed or is not in PATH.
  echo Install Gradle 8.7 + Android SDK, or use the GitHub Actions workflow.
  pause
  exit /b 1
)
gradle --no-daemon assembleRelease
if errorlevel 1 ( echo BUILD FAILED & pause & exit /b 1 )
echo.
echo APK: app\build\outputs\apk\release\
pause
