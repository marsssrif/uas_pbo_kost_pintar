@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -d out src\kostpintar\model\*.java src\kostpintar\pattern\*.java src\kostpintar\service\*.java src\kostpintar\main\*.java
if errorlevel 1 (
    echo Gagal mengompilasi program.
    pause
    exit /b 1
)
java -cp out kostpintar.main.Main
pause
