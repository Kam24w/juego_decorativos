@echo off
REM ─────────────────────────────────────────────────────
REM  RPG Hero Builder — Visual Edition
REM  Build & run script for Windows
REM ─────────────────────────────────────────────────────

set SRC=src\main\java
set OUT=out
set RES=resources
set MAIN=com.rpg.Main

echo Cleaning...
if exist %OUT% rmdir /s /q %OUT%
mkdir %OUT%

echo Compiling...
dir /s /b %SRC%\*.java > sources.txt
javac -d %OUT% -sourcepath %SRC% @sources.txt
del sources.txt

if %errorlevel% neq 0 (
    echo Compilation FAILED.
    pause
    exit /b 1
)

echo Starting server...
java -cp "%OUT%;%RES%" %MAIN%
pause
