$ErrorActionPreference = 'Stop'
New-Item -ItemType Directory -Force build/classes | Out-Null
$javaSources = @(Get-ChildItem src/main/java,src/test/java -Filter '*.java' -Recurse | ForEach-Object { $_.FullName })
& javac -encoding UTF-8 -d build/classes $javaSources
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& java -cp build/classes app.GreetingServiceTest
exit $LASTEXITCODE
