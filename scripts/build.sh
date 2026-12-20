#!/bin/sh
set -eu
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes src/main/java/Greeting.java src/test/java/GreetingTest.java
java -cp build/classes GreetingTest
