@echo off
set JAVA_HOME=C:\Users\GeorgiKovachev\joni\tools\jdk-17.0.8.1+1
set M2_HOME=C:\Users\GeorgiKovachev\joni\tools\apache-maven-3.9.4
set PATH=%JAVA_HOME%\bin;%M2_HOME%\bin;%PATH%

echo Testing Java...
java -version

echo.
echo Testing Maven...
mvn -version

echo.
echo Starting Spring Boot application...
cd backend
mvn spring-boot:run
