# TransportProject

Multimodal Logistics Management for transport.

TransportProject is a Java desktop application for managing shipments across road, air, and maritime transport modes. It models cargo, merchandise, distance, weight, volume, and database relationships through a JavaFX interface backed by MySQL.

## Features

- Manage road, air, and maritime shipments
- Register merchandise by weight and volume
- Associate merchandise with cargo shipments
- Persist transport and merchandise data in MySQL
- JavaFX desktop interface with FXML and CSS resources
- Database connection and schema scripts included
- PowerShell and batch scripts for compiling and running the application

## Technology

- Java
- JavaFX Controls and FXML
- MySQL
- MySQL Connector/J 8.4.0
- PowerShell and Windows batch scripts

## Project structure

```text
src/transport/       Java source files and database schema
resources/            JavaFX FXML and CSS resources
lib/                  MySQL Connector/J dependency
out/                  Compiled classes and copied runtime resources
build.ps1             Compile sources and test the database connection
build-and-run.ps1    Compile, copy resources, and launch the application
build.bat             Windows build helper
compile.bat           Windows compilation helper
run.bat               Windows launch helper
```

## Prerequisites

Install the following before running the application:

- JDK with `javac` and `java` available on `PATH`
- JavaFX SDK 25.0.1
- MySQL Server

The included PowerShell scripts currently expect JavaFX at:

```text
C:\javafx-sdk-25.0.1\lib
```

If JavaFX is installed elsewhere, update the `JAVAFX_PATH` value in the scripts.

## Database setup

1. Start MySQL.
2. Create the database and tables using `src/transport/transportdb.sql`.
3. Configure the credentials in `src/transport/DatabaseConnection.java` for your local environment.

The schema creates:

- `transportdb`
- `cargaison`
- `marchandise`

Do not commit production passwords or private database credentials.

## Build and run

From the repository root in PowerShell:

```powershell
.\build-and-run.ps1
```

To compile and test the database connection without launching the UI:

```powershell
.\build.ps1
```

The batch helpers can also be used from Windows Command Prompt:

```bat
build.bat
compile.bat
run.bat
```

The application entry point is:

```text
transport.TransportApplication
```

## Domain model

The application includes:

- `Cargaison`: base cargo model
- `CargaisonRoutiere`: road transport
- `CargaisonAerienne`: air transport
- `CargaisonMaritime`: maritime transport
- `Marchandise`: merchandise linked to a cargo
- `DatabaseConnection`: MySQL connectivity
- `TransportController`: JavaFX application controller

## License

No license has been specified yet. Add a license before distributing this project outside your organization.
