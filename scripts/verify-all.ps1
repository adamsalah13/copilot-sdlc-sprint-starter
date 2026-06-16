$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)
Write-Host "== Python =="
Push-Location "$Root/tracks/python"; python -m unittest; Pop-Location
Write-Host "== Node.js =="
Push-Location "$Root/tracks/node"; node orderService.test.js; Pop-Location
Write-Host "== Java =="
Push-Location "$Root/tracks/java"; if (Test-Path out) { Remove-Item -Recurse -Force out }; javac -d out src/main/java/com/example/copilot/*.java src/test/java/com/example/copilot/*.java; java -cp out com.example.copilot.OrderServiceTest; Pop-Location
if (Get-Command dotnet -ErrorAction SilentlyContinue) {
  Write-Host "== .NET =="
  Push-Location "$Root/tracks/dotnet"; dotnet run; Pop-Location
} else {
  Write-Host "== .NET skipped: dotnet CLI not found =="
}
