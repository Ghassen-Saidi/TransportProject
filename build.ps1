# Build script for Transport Project
Write-Host "Building Transport Management System..." -ForegroundColor Green

# Set paths
$JAVAFX_PATH = "C:\javafx-sdk-25.0.1\lib"
$MYSQL_JAR = "lib/mysql-connector-j-8.4.0.jar"

# List all Java files to compile
$javaFiles = @(
    "src/transport/DatabaseConnection.java",
    "src/transport/Marchandise.java",
    "src/transport/Cargaison.java",
    "src/transport/CargaisonRoutiere.java",
    "src/transport/CargaisonAerienne.java",
    "src/transport/CargaisonMaritime.java",
    "src/transport/MarchandiseNotFoundException.java",
    "src/transport/TransportController.java",
    "src/transport/TransportApplication.java"
)

# Compile
javac --module-path $JAVAFX_PATH `
      --add-modules javafx.controls,javafx.fxml `
      -cp $MYSQL_JAR `
      $javaFiles

if ($LASTEXITCODE -eq 0) {
    Write-Host "Compilation successful!" -ForegroundColor Green
    
    # Test if DatabaseConnection works
    Write-Host "`nTesting database connection..." -ForegroundColor Cyan
    java -cp "src;lib/mysql-connector-j-8.4.0.jar" transport.DatabaseConnection
} else {
    Write-Host "Compilation failed!" -ForegroundColor Red
}