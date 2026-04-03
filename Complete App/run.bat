@echo off

set FX_PATH=C:\javafx-sdk\lib

REM Clean old build
if exist out rmdir /s /q out

echo Compiling project...

if not exist out mkdir out

dir /s /b src\main\java\*.java > sources.txt

javac --module-path "%FX_PATH%" --add-modules javafx.controls,javafx.fxml ^
-cp "lib\sqlite-jdbc.jar;lib\jbcrypt.jar" ^
-d out @sources.txt

if %errorlevel% neq 0 (
    echo Compilation failed.
    pause
    exit /b
)

REM ===== COPY RESOURCES (CRITICAL FIX) =====
xcopy /E /I /Y src\main\resources out\

echo Running application...

java --module-path "%FX_PATH%" --add-modules javafx.controls,javafx.fxml ^
-cp "out;lib\sqlite-jdbc.jar;lib\jbcrypt.jar" ^
app.Main

pause