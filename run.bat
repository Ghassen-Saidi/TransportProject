@echo off
echo Running Transport Management System...

:: Set paths
set JAVAFX_PATH=C:\javafx-sdk-25.0.1\lib
set MYSQL_JAR=lib\mysql-connector-j-8.4.0.jar

:: Run the application
java --module-path "%JAVAFX_PATH%;%MYSQL_JAR%" ^
     --add-modules javafx.controls,javafx.fxml ^
     -cp "out;%MYSQL_JAR%" ^
     transport.TransportApplication

pause