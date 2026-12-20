#!/bin/sh
set -eu
mkdir -p build/classes
find src/main/java src/test/java -name '*.java' -print0 | xargs -0 javac -encoding UTF-8 -d build/classes
java -cp build/classes app.GreetingServiceTest
