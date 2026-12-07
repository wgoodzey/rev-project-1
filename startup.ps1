# Push/Pop so the caller's shell ends up back where it started
Push-Location $PSScriptRoot
$app = $null

try {
  Remove-Item -Path "reports/screenshots/*", "reports/cucumber-report.html", "reports/cucumber-report.xml" `
    -Force -ErrorAction SilentlyContinue

  $app = Start-Process java -NoNewWindow -PassThru -ArgumentList @(
    "-jar", "Planetarium-1.0.jar",
    "--database-url", "jdbc:sqlite:planetarium.db",
    "--planetarium-url", "localhost:8080",
    "--environment", "test"
  )

  Start-Sleep -Seconds 5
  curl.exe -X POST http://localhost:8080/reset
  Wait-Process -Id $app.Id
} finally {
  if ($app) { Stop-Process -Id $app.Id -ErrorAction SilentlyContinue }
  Pop-Location
}