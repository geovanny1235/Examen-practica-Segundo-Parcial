@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not exist out mkdir out
powershell -NoProfile -ExecutionPolicy Bypass -Command "javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName"
if errorlevel 1 (
  echo Error al compilar.
  pause
  exit /b 1
)
java -Dfile.encoding=UTF-8 -cp out pruebas.PruebasSIGAC
pause

