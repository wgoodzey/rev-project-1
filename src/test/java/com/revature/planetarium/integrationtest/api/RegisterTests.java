package com.revature.planetarium.integrationtest.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Map;

import static org.hamcrest.Matchers.equalTo;

public class RegisterTests {
    private static final String VALID_USERNAME = "U_3r-";
    private static final String VALID_PASSWORD = "Pass5";

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "http://localhost:8080";
    }

    @BeforeEach
    public void resetDatabase() {
        RestAssured.post("/reset");
    }

    @AfterAll
    public static void tearDown() {
        RestAssured.post("/reset");
    }

    @ParameterizedTest
    @CsvSource({
            "U_3r-, Pass5",
            "U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-, Pass5Pass5Pass5Pass5Pass5Pass5",
            "U_3r-, Pa5_-",
    })
    public void registerSuccess(String username, String password) {
        Map<String, String> credentials = Map.of("username", username, "password", password);

        register(credentials)
                .statusCode(StatusCode.CREATED.code)
                .body(equalTo("User created successfully"));

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post("/login")
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.OK.code)
                .body("username", equalTo(username));
    }

    @ParameterizedTest
    @CsvSource({
            "''",
            "U_3r",
            "U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-c",
            "U_3r/",
            "4_3rdgfds",
            "Batman",
    })
    public void registerInvalidUsername(String username) {
        register(Map.of("username", username, "password", VALID_PASSWORD))
                .statusCode(StatusCode.BAD_REQUEST.code)
                .body(equalTo("Invalid username"));
    }

    @ParameterizedTest
    @CsvSource({
            "''",
            "Pas5",
            "Pass5Pass5Pass5Pass5Pass5000000",
            "5Pass5Pass5Pass5Pass5Pass5",
            "Pass5!",
            "Uddrd",
            "pass5",
            "PASS5",
    })
    public void registerInvalidPassword(String password) {
        register(Map.of("username", VALID_USERNAME, "password", password))
                .statusCode(StatusCode.BAD_REQUEST.code)
                .body(equalTo("Invalid password"));
    }

    @Test
    public void registerMissingUsername() {
        register(Map.of("password", VALID_PASSWORD))
                .statusCode(StatusCode.BAD_REQUEST.code)
                .body(equalTo("Invalid username"));
    }

    @Test
    public void registerMissingPassword() {
        register(Map.of("username", VALID_USERNAME))
                .statusCode(StatusCode.BAD_REQUEST.code)
                .body(equalTo("Invalid password"));
    }

    private ValidatableResponse register(Map<String, String> credentials) {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post("/register")
                .then()
                .log().ifValidationFails();
    }
}
