#!/bin/sh
set -eu
cd "$(dirname "$0")"
javac -encoding UTF-8 --release 17 -d out src/main/java/ru/edu/pr11/*.java
java -cp out ru.edu.pr11.SelfCheck "$@"
