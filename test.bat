@echo off
setlocal
cd /d "%~dp0"
if not defined JAVA_HOME for /d %%E in ("%USERPROFILE%\.vscode\extensions\redhat.java-*") do for /d %%D in ("%%E\jre\*") do if exist "%%D\bin\javac.exe" set "JAVA_HOME=%%D"
if defined JAVA_HOME set "PATH=%JAVA_HOME%\bin;%PATH%"
if exist "..\apache-maven-3.9.9\bin\mvn.cmd" set "PATH=%CD%\..\apache-maven-3.9.9\bin;%PATH%"
call mvn -B -ntp test
