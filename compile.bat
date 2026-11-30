@echo off
echo Compiling Transport Management System...

:: Set paths
set JAVAFX_PATH=C:\javafx-sdk-25.0.1\lib
set MYSQL_JAR=lib\mysql-connector-j-8.4.0.jar

:: Compile all Java files
javac --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.fxml ^
      -d out ^
      src/transport/*.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b %ERRORLEVEL%
)

echo Compilation successful!
echo Copying FXML and CSS files to output directory...

:: Copy resources
xcopy /Y /E resources\* out\transport\

echo Ready to run!
pause