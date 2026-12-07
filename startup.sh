#!/usr/bin/env bash
cd "$(dirname "$0")"
trap 'kill $(jobs -p) 2>/dev/null' EXIT

rm reports/screenshots/* reports/cucumber-report.html reports/cucumber-report.xml

java -jar Planetarium-1.0.jar \
  --database-url "jdbc:sqlite:planetarium.db" \
  --planetarium-url localhost:8080 \
  --environment test &

sleep 5
curl -X POST http://localhost:8080/reset
wait