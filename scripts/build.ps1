$ErrorActionPreference = 'Stop'
New-Item -ItemType Directory -Force build/classes | Out-Null
& javac -encoding UTF-8 -d build/classes src/main/java/Greeting.java src/test/java/GreetingTest.java
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& java -cp build/classes GreetingTest
exit $LASTEXITCODE
