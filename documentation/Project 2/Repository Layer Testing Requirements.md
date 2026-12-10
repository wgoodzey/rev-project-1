# Repository Layer Testing Requirements
This document outlines the testing requirements for the Repository layer of the Planetarium application

Repository tests run against a real database (SQLite3). Set up the database with the `setup-reset.sql` script at the location of your `DATABASE_URL` environment variable, and reset it between tests (re-run the script, or use the `/reset` route when the application is running with `ENVIRONMENT=test`) to prevent test pollution

## User DAO
- All listed methods should have a Positive Integration Test validating functionality
- All listed methods should have Negative Integration Tests validating any associated requirements are enforced

### User Creation
- **Method**: `createUser`
- **Input**: `User` object with `username` and `password` fields set
    - `id` should be set to 0
- **Expected Output**:
    - **Success**:
        - `User` object returned with assigned `id` inside an `Optional` object
    - **Failure**:
        - `SQLException`s should be unhandled
            - exception messages should indicate what constraint or rule was broken in the database

### User Retrieval
- **Method**: `findUserByUsername`
- **Input**: username data as a `String` object
- **Expected Output**:
    - **Success**:
        - `User` object returned inside an `Optional` object
    - **Failure**:
        - empty `Optional` object returned

## Planet DAO
- All listed methods should have a Positive Integration Test validating functionality
- All listed methods should have Negative Integration Tests validating any associated requirements are enforced

### Planet Creation
- **Method**: `createPlanet`
- **Input**: `Planet` object with `planetName`, `ownerId`, and optional `imageData` fields set
    - `planetId` should be set to 0
- **Expected Output**:
    - **Success**:
        - `Planet` object returned with assigned `planetId` inside an `Optional` object
    - **Failure**:
        - `SQLException`s should be unhandled
            - exception messages should indicate what constraint or rule was broken in the database

### Planet Retrieval for User
- **Method**: `readPlanetsByOwner`
- **Input**: user id as `int` primitive
- **Expected Output**:
    - **Success**:
        - `Planet` objects returned inside an `ArrayList` object
    - **Failure**:
        - empty `List` object returned

### Planet Retrieval by Name
- **Method**: `readPlanet`
- **Input**: planet name as `String` object
- **Expected Output**:
    - **Success**:
        - `Planet` object returned inside an `Optional` object
    - **Failure**:
        - empty `Optional` object returned

### Planet Deletion
- **Method**: `deletePlanet`
- **Input**: planet name as `String` object
- **Expected Output**:
    - **Success**:
        - true `boolean`
    - **Failure**:
        - false `boolean`

## Moon DAO
- All listed methods should have a Positive Integration Test validating functionality
- All listed methods should have Negative Integration Tests validating any associated requirements are enforced

### Moon Creation
- **Method**: `createMoon`
- **Input**: `Moon` object with `moonName`, `ownerId` and optional `imageData` fields set
    - `moonId` should be set to 0
- **Expected Output**:
    - **Success**:
        - `Moon` object returned with assigned `moonId` inside an `Optional` object
    - **Failure**:
        - `SQLException`s should be unhandled
            - exception messages should indicate what constraint or rule was broken in the database

### Moon Retrieval for Planet
- **Method**: `readMoonsByPlanet`
- **Input**: planet id as `int` primitive
- **Expected Output**:
    - **Success**:
        - `Moon` objects returned inside an `ArrayList` object
    - **Failure**:
        - empty `List` object returned

### Moon Retrieval by Name
- **Method**: `readMoon`
- **Input**: moon name as `String` object
- **Expected Output**:
    - **Success**:
        - `Moon` object returned inside an `Optional` object
    - **Failure**:
        - empty `Optional` object returned

### Moon Deletion
- **Method**: `deleteMoon`
- **Input**: moon name as `String` object
- **Expected Output**:
    - **Success**:
        - true `boolean`
    - **Failure**:
        - false `boolean`
