@echo off
echo Checking Java installation...
java -version
if errorlevel 1 (
    echo Java is not installed or not in PATH
    echo Please install Java 21 from https://adoptium.net/
    pause
    exit /b 1
)

echo.
echo Downloading Maven Wrapper...
powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri 'https://github.com/takari/maven-wrapper/archive/maven-wrapper-0.5.6.tar.gz' -OutFile 'maven-wrapper.tar.gz'}" || (
    echo Failed to download Maven Wrapper
    pause
    exit /b 1
)

echo.
echo Setting up Maven Wrapper...
mkdir .mvn
mkdir .mvn\wrapper
tar -xzf maven-wrapper.tar.gz -C .mvn\wrapper --strip-components=1 maven-wrapper-0.5.6/maven-wrapper

echo.
echo Creating mvnw.cmd...
echo @echo off > mvnw.cmd
echo set DIR=%%~dp0 >> mvnw.cmd
echo set JAVA_HOME=%%JAVA_HOME%% >> mvnw.cmd
echo set MVN_OPTS= >> mvnw.cmd
echo "%%DIR%%\.mvn\wrapper\maven-wrapper.jar" %%MVN_OPTS%% -Dmaven.home=%%DIR%%\.mvn\wrapper\maven-home -Dmaven.multiModuleProjectDirectory=%%DIR%% %%* >> mvnw.cmd

echo.
echo Cleaning and building project...
call mvnw.cmd clean compile -U

if errorlevel 1 (
    echo.
    echo Build failed! Trying alternative approach...
    call :alternative_build
) else (
    echo.
    echo Build successful!
)

pause
exit /b 0

:alternative_build
echo.
echo Alternative build approach...
echo Downloading dependencies manually...
call mvnw.cmd dependency:resolve
call mvnw.cmd compile
exit /b