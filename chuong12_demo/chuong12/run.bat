@echo off
chcp 65001 >nul
setlocal
if not exist out mkdir out
if exist sources.txt del sources.txt
for /r "src" %%f in (*.java) do echo "%%f">>sources.txt
javac -encoding UTF-8 -d out @sources.txt
if errorlevel 1 (
  echo.
  echo [LOI] Bien dich that bai - xem thong bao phia tren.
  if exist sources.txt del sources.txt
  pause
  exit /b 1
)
java -Dstdout.encoding=UTF-8 -Dfile.encoding=UTF-8 -cp out ch12.demo.DemoMain
if exist sources.txt del sources.txt
pause
