package com.revature.planetarium.integrationtest.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Map;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.nullValue;

public class GetPlanetsByOwnerTests {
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
            "Batman, Iamthenight1939, 1, Earth",
            "Superman, Iamop1938, 2, Mars",
    })
    public void getPlanetsSuccess(String username, String password, int planetId, String planetName) {
        ExtractableResponse<Response> user = login(username, password);
        int userId = user.path("id");

        getPlanets(user.cookie("JSESSIONID"), userId)
                .statusCode(StatusCode.OK.code)
                .contentType(ContentType.JSON)
                .body("$", hasSize(1))
                .body("[0].planetId", equalTo(planetId))
                .body("[0].planetName", equalTo(planetName))
                .body("[0].ownerId", equalTo(userId))
                .body("[0].imageData", notNullValue());
    }

    @Test
    public void getMultiplePlanets() {
        ExtractableResponse<Response> user = login("Batman", "Iamthenight1939");
        String cookie = user.cookie("JSESSIONID");
        int userId = user.path("id");

        RestAssured.given()
                .cookie("JSESSIONID", cookie)
                .contentType(ContentType.JSON)
                .body(Map.of("planetName", "planetName", "ownerId", userId))
                .when()
                .post("/planetarium/user/" + userId + "/planet")
                .then()
                .statusCode(StatusCode.CREATED.code);

        getPlanets(cookie, userId)
                .statusCode(StatusCode.OK.code)
                .body("$[*].planetName", contains("Earth", "planetName"))
                .body("$[*].ownerId", everyItem(equalTo(userId)))
                .body("[1].imageData", nullValue());
    }

    @Test
    public void getPlanetsUserHasNone() {
        Map<String, String> credentials = Map.of("username", "U_3r-", "password", "Pass5");

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post("/register")
                .then()
                .statusCode(StatusCode.CREATED.code);

        ExtractableResponse<Response> user = login("U_3r-", "Pass5");

        getPlanets(user.cookie("JSESSIONID"), user.path("id"))
                .statusCode(StatusCode.OK.code)
                .body("$", hasSize(0));
    }

    @Test
    public void getPlanetsNotOwnedByUser() {
        String batmanCookie = login("Batman", "Iamthenight1939").cookie("JSESSIONID");
        int supermanId = login("Superman", "Iamop1938").path("id");

        getPlanets(batmanCookie, supermanId)
                .body(not(containsString("Mars")));
    }

    @Test
    public void getPlanetsUnauthenticated() {
        RestAssured.given()
                .when()
                .get("/planetarium/user/1/planet")
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.UNAUTHORIZED.code)
                .contentType(ContentType.HTML);
    }

    private ExtractableResponse<Response> login(String username, String password) {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .body(Map.of("username", username, "password", password))
                .when()
                .post("/login")
                .then()
                .statusCode(StatusCode.OK.code)
                .extract();
    }

    private ValidatableResponse getPlanets(String cookie, int ownerId) {
        return RestAssured.given()
                .cookie("JSESSIONID", cookie)
                .when()
                .get("/planetarium/user/" + ownerId + "/planet")
                .then();
    }
}
