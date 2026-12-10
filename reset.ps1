Push-Location $PSScriptRoot

Remove-Item -Path "reports/screenshots/*", "reports/cucumber-report.html", "reports/cucumber-report.xml" `
  -Force -ErrorAction SilentlyContinue

Start-Sleep -Seconds 5
curl.exe -X POST http://localhost:8080/reset
Write-Host "planetarium.db is reset."

Pop-Location
