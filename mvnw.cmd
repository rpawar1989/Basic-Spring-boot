@echo off
setlocal

set "PROJECT_DIR=%~dp0microquest"

if not exist "%PROJECT_DIR%\mvnw.cmd" (
    echo ERROR: Could not find the MicroQuest project at "%PROJECT_DIR%".
    exit /b 1
)

pushd "%PROJECT_DIR%"
if errorlevel 1 exit /b 1

call mvnw.cmd %*
set "EXIT_CODE=%ERRORLEVEL%"

popd
exit /b %EXIT_CODE%
