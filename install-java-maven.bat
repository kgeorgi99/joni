@echo off
echo Installing Java and Maven...

echo.
echo Checking if winget is available...
winget --version >nul 2>&1
if %errorlevel% == 0 (
    echo Installing Java 17 with winget...
    winget install Eclipse.Temurin.17.JDK
    
    echo Installing Maven with winget...
    winget install Apache.Maven
    
    echo.
    echo Installation complete! Please restart your terminal or VS Code.
    echo Then verify with: java -version and mvn -version
) else (
    echo winget not available. Please install manually:
    echo.
    echo 1. Java 17: https://adoptium.net/
    echo 2. Maven: https://maven.apache.org/download.cgi
    echo.
    echo Or install winget first: https://github.com/microsoft/winget-cli
)

pause
