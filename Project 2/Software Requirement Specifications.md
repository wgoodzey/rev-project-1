# Software Requirements Specification
This document contains the security and software requirements for the Planetarium application. It also contains updated requirements for Sprint 2.

## Security Requirements
- Passwords should never be visible in plain text
- Users should only be able to interact with resources they have added to the Planetarium
- Only logged-in Users should be able to access the Planetarium home page

## Software Requirements

### User Objects
- Users should have unique usernames
- Usernames and passwords should be between 5-30 characters
- Usernames and passwords should start with a letter
- Usernames should support lower case, upper case, numeric characters, underscores, and dashes
- Passwords should contain a lower case, upper case, and numeric character
- Passwords should support underscores and dashes

### Planet Objects
- Planet names should be between 1-30 characters
- Planet names should support lower case, upper case, numeric characters, white space, underscores, and dashes
- Planets should have unique names
- Planets should be “owned” by the user that added it to the Planetarium
- Planets should allow adding an associated image, but an image should not be required for the data to be added to the database
    - JPEG & PNG should be supported

### Moon Objects
- Moon names should be between 1-30 characters
- Moon names should support lower case, upper case, numeric characters, white space, underscores, and dashes
- Moons should have unique names
- Moons should be “owned” by the Planet the User adding the moon associated it with
- Moons should be deleted if their "owner" planet is deleted from the database
- Moons should allow adding an associated image, but an image should not be required for the data to be added to the database
    - JPEG & PNG should be supported

## Assumptions
- Planet and Moon names are unique globally across all users, not just within a single owner's collection
- "Earth", "Mars", "Luna", and "Titan" are reserved seed names provided by the application's setup script and cannot be claimed by new users

## Database Migration Requirements (STRETCH GOAL)
- The Planetarium should transition from using SQLite to a cloud-based database

## DevOps Requirements (STRETCH GOAL)
- Jenkins should be set up on a cloud instance
- A Jenkins Job should be configured for building new Planetarium Jar files

## Defect Remediation Requirements
- Defects discovered during testing should be reported with defect reports linked to the appropriate issues
- Fixing reported defects is a stretch goal, whether the defect was discovered in Sprint 1 or Sprint 2
- If a defect is fixed, retesting should be performed to validate the fix
- If a defect is fixed, new test results should be generated to log the fix

## Development Requirements (STRETCH GOAL)
- Development should continue on the Planetarium
    - BDD should be used when creating new features
    - TDD should be used when creating new features and for refactoring old features

### Development Pathways
The development pathways listed below are suggestions for teams to continue development work on the Planetarium. If the team has a different idea for continuing development the stakeholder should be informed:
- Update Planetarium Visuals
- Add feature to update data of Planetarium resources
- Update creation feature to add more information about Planetarium resources
- Add more resource types that can be stored in the Planetarium
- Add a public viewing feature for the Planetarium that lets non-users view the discoveries stored in the Planetarium
- Update the Jenkins Job to further automate the CICD pipeline for the Planetarium
- Add logging to the application
