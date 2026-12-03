Set-Location (Join-Path $PSScriptRoot "Project 1")

$app = Start-Process java -NoNewWindow -PassThru -ArgumentList @(
  "-jar", "Planetarium-1.0.jar",
  "--database-url", "jdbc:sqlite:planetarium.db",
  "--planetarium-url", "localhost:8080",
  "--environment", "test"
)

try {
  Start-Sleep -Seconds 5
  curl.exe -X POST http://localhost:8080/reset
  Wait-Process -Id $app.Id
} finally {
  Stop-Process -Id $app.Id -ErrorAction SilentlyContinue
  Set-Location (Join-Path $PSScriptRoot "")
}