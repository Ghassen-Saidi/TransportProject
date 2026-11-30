# Build and Run Script for Transport Management System
Write-Host "Building Transport Management System..." -ForegroundColor Green

# Clear output directory
if (Test-Path "out") {
    Remove-Item -Recurse -Force out
}
New-Item -ItemType Directory -Force out | Out-Null

# Set paths
$JAVAFX_PATH = "C:\javafx-sdk-25.0.1\lib"
$MYSQL_JAR = "lib/mysql-connector-j-8.4.0.jar"

# Get all Java files
$javaFiles = Get-ChildItem -Path "src/transport" -Filter "*.java" | 
             Select-Object -ExpandProperty FullName

# Compile all files
Write-Host "Compiling Java files..." -ForegroundColor Cyan
javac --module-path "$JAVAFX_PATH" `
      --add-modules javafx.controls,javafx.fxml `
      -cp "$MYSQL_JAR" `
      -d out `
      $javaFiles

if ($LASTEXITCODE -ne 0) {
    Write-Host "Compilation failed!" -ForegroundColor Red
    exit 1
}

# Copy resources
Write-Host "Copying resources..." -ForegroundColor Cyan
Copy-Item -Path "resources/*" -Destination "out/" -Recurse -Force

Write-Host "Build successful!" -ForegroundColor Green
Write-Host "`nStarting application..." -ForegroundColor Yellow

# Run the application
java --module-path "$JAVAFX_PATH;$MYSQL_JAR" `
     --add-modules javafx.controls,javafx.fxml `
     -cp "out;$MYSQL_JAR" `
     transport.TransportApplication