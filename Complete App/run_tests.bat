@echo off

REM ====== SET YOUR JAVAFX PATH ======
set FX_PATH=C:\javafx-sdk\lib

echo Cleaning old build...
if exist out rmdir /s /q out

echo Creating output folder...
mkdir out

echo Collecting source files...

REM Collect main sources
dir /s /b src\main\java\*.java > sources.txt

REM Collect test sources
dir /s /b src\test\java\*.java >> sources.txt

echo Compiling project...

javac --module-path "%FX_PATH%" --add-modules javafx.controls,javafx.fxml ^
-cp "lib\sqlite-jdbc.jar;lib\jbcrypt.jar" ^
-d out @sources.txt

if %errorlevel% neq 0 (
    echo Compilation failed.
    pause
    exit /b
)

echo Copying resources...
xcopy /E /I /Y src\main\resources out\ > nul

echo Running tests...

java --module-path "%FX_PATH%" --add-modules javafx.controls,javafx.fxml ^
-cp "out;lib\sqlite-jdbc.jar;lib\jbcrypt.jar" ^
TestRunner

echo.
echo Tests finished.
pause