@echo off
setlocal
cd /d "%~dp0"
if not defined JAVA_HOME for /d %%E in ("%USERPROFILE%\.vscode\extensions\redhat.java-*") do for /d %%D in ("%%E\jre\*") do if exist "%%D\bin\javac.exe" set "JAVA_HOME=%%D"
if defined JAVA_HOME set "PATH=%JAVA_HOME%\bin;%PATH%"
javac -encoding UTF-8 --release 17 -d out src/main/java/ru/edu/pr11/*.java || exit /b 1
java -cp out ru.edu.pr11.SelfCheck %*
