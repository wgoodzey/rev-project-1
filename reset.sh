#!/usr/bin/env bash
cd "$(dirname "$0")"

rm reports/screenshots/* reports/cucumber-report.html reports/cucumber-report.xml

sleep 5
curl -X POST http://localhost:8080/reset
echo "planetarium.db is reset."
