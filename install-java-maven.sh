#!/bin/bash

echo "Installing Java and Maven for Windows..."

# Try different package managers
if command -v winget &> /dev/null; then
    echo "Using winget to install Java and Maven..."
    winget install Eclipse.Temurin.17.JDK
    winget install Apache.Maven
    
elif command -v choco &> /dev/null; then
    echo "Using Chocolatey to install Java and Maven..."
    choco install openjdk17 maven -y
    
elif command -v scoop &> /dev/null; then
    echo "Using Scoop to install Java and Maven..."
    scoop bucket add java
    scoop install openjdk17 maven
    
else
    echo "No package manager found. Installing Scoop first..."
    
    # Install Scoop
    if command -v powershell &> /dev/null; then
        powershell -Command "Set-ExecutionPolicy RemoteSigned -Scope CurrentUser -Force; Invoke-RestMethod get.scoop.sh | Invoke-Expression"
        
        # Add Scoop to PATH for current session
        export PATH="$HOME/scoop/shims:$PATH"
        
        # Install Java and Maven with Scoop
        scoop bucket add java
        scoop install openjdk17 maven
    else
        echo "PowerShell not available. Please install manually:"
        echo "1. Java 17: https://adoptium.net/"
        echo "2. Maven: https://maven.apache.org/download.cgi"
        exit 1
    fi
fi

echo ""
echo "Installation complete!"
echo "Please restart your terminal or VS Code to refresh PATH."
echo ""
echo "Then verify installation with:"
echo "  java -version"
echo "  mvn -version"
