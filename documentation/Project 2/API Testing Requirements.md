# API Testing Requirements
This document contains the endpoint data that needs to be tested via integration testing for the Planetarium API. The JSON templates provided show the structure of the expected request and response bodies. Hard coded responses are provided where applicable, otherwise placeholder values are used. Error responses are plain-text messages, not JSON objects

## General Notes
- All `/planetarium/*` endpoints require an active session. Requests without one return **401** with the login page (HTML), not a JSON error body
- The `/reset` route is available when the application is started with `ENVIRONMENT=test`; it restores the database to its seeded state and should be used to reset test data between tests

## User Endpoints
### Login
- **Method**: POST
- **URL**: `/login`
- **Body**:
```json
{
    "username":"",
    "password":""
}
```
- **Response**:
    - status code:
        - success: 200
        - fail: 400
```json
// success
{
    "id": 0,
    "username": "",
    "password": null
}
```
```
// fail
Invalid credentials
```

### Register
- **Method**: POST
- **URL**: `/register`
- **Body**:
```json
{
    "username":"",
    "password":""
}
```
- **Response**:
    - status code:
        - success: 201
        - fail: 400
    - the success body is the message string, not a JSON object
```json
// success
"User created successfully"
```
```
// fail: invalid username
Invalid username
```
```
// fail: invalid password
Invalid password
```

### Logout
- **Method**: POST
- **URL**: `/logout`
- **Body**: None
- **Response**:
    - status code: 401
    - body: `Logged out`

## Planet Endpoints
### Get Planets by Owner ID
- **Method**: GET
- **URL**: `/planetarium/user/{ownerId}/planet`
- **Body**: None
- **Response**:
    - status code: 200
```json
[
    {
        "planetId": 0,
        "planetName": "",
        "ownerId": 0,
        "imageData": ""
    },
    ...
]
```
### Create Planet
- **Method**: POST
- **URL**: `/planetarium/user/{ownerId}/planet`
- **Body**:
```json
// with image data
{
    "planetName": "",
    "ownerId": 0,
    "imageData": ""
}
```
```json
// without image data
{
    "planetName": "",
    "ownerId": 0
}
```
- **Response**:
    - status code:
        - success: 201
        - fail: 400
```
// fail: Invalid name
Invalid planet name
```
```
// fail: Invalid owner ID
Invalid owner identifier
```
```
// fail: invalid file type
Invalid file type
```
### Delete Planet
- **Method**: DELETE
- **URL**: `/planetarium/user/{ownerId}/planet/{identifier}`
- **Body**: None
- **Response**:
    - status code:
        - success: 204
        - fail: 400
```
// fail: no planet with given name
Invalid planet name
```
```
// fail: planet not owned by the user
Invalid planet name
```

## Moon Endpoints
### Get Moons by User ID
- **Method**: GET
- **URL**: `/planetarium/user/{userId}/moon`
- **Body**: None
- **Response**:
    - status code: 200
```json
[
    {
        "moonId": 0,
        "moonName": "",
        "ownerId": 0,
        "imageData": ""
    },
    ...
]
```
### Create Moon
- **Method**: POST
- **URL**: `/planetarium/planet/{planetId}/moon`
- **Body**:
```json
// with image data
{
    "moonName": "",
    "ownerId": 0,
    "imageData": ""
}
```
```json
// without image data
{
    "moonName": "",
    "ownerId": 0
}
```
- **Response**:
    - status code:
        - success: 201
        - fail: 400
```
// fail: Invalid moon name
Invalid moon name
```
```
// fail: Invalid owning planet
Invalid planet identifier
```
```
// fail: Invalid file type
Invalid file type
```
### Delete Moon
- **Method**: DELETE
- **URL**: `/planetarium/moon/{identifier}`
- **Body**: None
- **Response**:
    - status code:
        - success: 204
        - fail: 400
```
// fail: moon does not exist
Could not delete the moon
```
```
// fail: moon not owned by the requesting user
Invalid planet identifier
```
