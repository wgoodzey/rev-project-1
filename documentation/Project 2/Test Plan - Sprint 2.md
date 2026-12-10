# Planetarium Test Plan
This document outlines the Test Objectives and the Testing, Reporting, and Defect Reporting requirements for the Planetarium application in this second Sprint

## Test Objectives
- Validate the API controllers receive user requests and format responses correctly
- Validate the Service layer enforces business logic
- Validate the Repository correctly interacts with the Planetarium database
- Discover and report defects in the Planetarium application

## Testing Requirements
- [API Testing Requirements](API%20Testing%20Requirements.md)
- [Service Layer Testing Requirements](Service%20Layer%20Testing%20Requirements.md)
- [Repository Layer Testing Requirements](Repository%20Layer%20Testing%20Requirements.md)

## Reporting Requirements
All tests have the following reporting requirements:
- results should be saved in HTML format for ease of reading
- results should be saved in XML format for integrating the test results with previous and future results

## Defect Reporting Requirements
- All discovered defects should have an associated defect report created
    - similar/related defects may share a single defect report
- Defect reports should be linked to the appropriate issues
- Fixing reported defects is a stretch goal; reporting them is the required deliverable
