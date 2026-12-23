package com.revature.planetarium.integrationtest.api;

import com.revature.planetarium.Main;
import io.restassured.RestAssured;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Map;
import java.util.UUID;

public class DeletePlanetTests {
    private static String planetarium;
    private static String planetariumCookie;
    private static int batmanUserId;

    @BeforeAll
    public static void setup() {
        Main.main(new String[] {
                "--database-url", "jdbc:sqlite:planetarium.db",
                "--planetarium-url", "localhost:8080",
                "--environment", "test"
        });

        RestAssured.baseURI = "http://localhost:8080";

        planetarium = "/planetarium";
    }

    @BeforeEach
    public void resetAndLogin() {
        RestAssured.post("reset");

        Map<String, String> credentials = Map.of("username", "Batman", "password", "Iamthenight1939");

        ExtractableResponse<Response> loginResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post("/login")
                .then()
                .log().ifValidationFails(LogDetail.BODY)
                .statusCode(StatusCode.OK.code)
                .extract();

        planetariumCookie = loginResponse.cookie("JSESSIONID");
        batmanUserId = loginResponse.path("id");
    }

    @Test
    public void deletePlanetSuccess() {
        String uniquePlanetName = generateRandomPlanetName();

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .contentType(ContentType.JSON)
                .body(Map.of("planetName", uniquePlanetName, "ownerId", batmanUserId))
                .when()
                .post(planetarium + "/user/" + batmanUserId + "/planet")
                .then()
                .statusCode(201);

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .when()
                .delete(planetarium + "/user/" + batmanUserId + "/planet/" + uniquePlanetName)
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.NO_CONTENT.code);
    }

    @ParameterizedTest
    @CsvSource({"1000", "invalid_id", "NonExistentPlanet"})
    public void deletePlanetDoesNotExist(String invalidId) {
        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .when()
                .delete(planetarium + "/user/" + batmanUserId + "/planet/" + invalidId)
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.BAD_REQUEST.code);
    }

    @Test
    public void deletePlanetNotOwnedByUser() {
        String randomUser = "User_" + UUID.randomUUID().toString().substring(0, 8);
        Map<String, String> randomUserCredentials = Map.of("username", randomUser, "password", "Password123");

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(randomUserCredentials)
                .when()
                .post("/register")
                .then()
                .statusCode(StatusCode.CREATED.code);

        ExtractableResponse<Response> otherUserLoginResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(randomUserCredentials)
                .when()
                .post("/login")
                .then()
                .statusCode(StatusCode.OK.code)
                .extract();

        String otherCookie = otherUserLoginResponse.cookie("JSESSIONID");
        int otherUserId = otherUserLoginResponse.path("id");

        String otherPlanetName = generateRandomPlanetName();

        RestAssured.given()
                .cookie("JSESSIONID", otherCookie)
                .contentType(ContentType.JSON)
                .body(Map.of("planetName", otherPlanetName, "ownerId", otherUserId))
                .when()
                .post(planetarium + "/user/" + otherUserId + "/planet")
                .then()
                .statusCode(StatusCode.CREATED.code);

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .when()
                .delete(planetarium + "/user/" + otherUserId + "/planet/" + otherPlanetName)
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.BAD_REQUEST.code);
    }

    @Test
    public void deletePlanetUnauthenticated() {
        RestAssured.given()
                .when()
                .delete(planetarium + "/user/" + batmanUserId + "/planet/Earth")
                .then()
                .statusCode(StatusCode.UNAUTHORIZED.code);
    }

    private String generateRandomPlanetName() {
        return "Planet_" + UUID.randomUUID().toString().substring(0, 8);
    }
}
