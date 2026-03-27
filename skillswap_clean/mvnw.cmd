@echo off
set MAVEN_VERSION=3.9.6
set MAVEN_HOME=%USERPROFILE%\.m2\wrapper\dists\apache-maven-%MAVEN_VERSION%
if not exist "%MAVEN_HOME%" (
    echo Downloading Maven %MAVEN_VERSION%...
    curl -fsSL https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip -o "%TEMP%\maven.zip"
    powershell -command "Expand-Archive '%TEMP%\maven.zip' '%USERPROFILE%\.m2\wrapper\dists\'"
    del "%TEMP%\maven.zip"
)
"%MAVEN_HOME%\bin\mvn.cmd" %*
