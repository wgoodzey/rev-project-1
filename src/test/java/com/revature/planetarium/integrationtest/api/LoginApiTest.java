package com.revature.planetarium.integrationtest.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class LoginApiTest {
    private static String login;

    @BeforeAll
    public static void setup(){
        RestAssured.baseURI = "http://localhost:8080";
        login = "/login";
    }

    @ParameterizedTest
    @CsvSource({
            "Batman, Iamthenight1939",
            "Superman, Iamop1938",
    })
    public void happyPathSendRequestData(String username, String password){
        Map<String, String> loginBody = Map.of("username", username, "password", password);

        given()
                .contentType(ContentType.JSON)
                .body(loginBody)
                .when()
                .post(login)
                .then()
                .statusCode(200)
                .body("id", greaterThan(0))
                .body("username", equalTo(username))
                .body("password", nullValue());
    }

    @ParameterizedTest
    @CsvSource({
            "InvalidUsername, Iamthenight1939",
            "Superman, WrongPassword",
            "'', Iamop1938",
            "Batman, ''",
    })
    public void sadPathSendRequestData(String username, String password){
        Map<String, String> loginBody = Map.of("username", username, "password", password);

        given()
                .contentType(ContentType.JSON)
                .body(loginBody)
                .when()
                .post(login)
                .then()
                .statusCode(400)
                .body(equalTo("Invalid credentials"));
    }
}
