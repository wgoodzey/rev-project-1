package com.revature.planetarium.integrationtest.api;

import com.revature.planetarium.Main;
import com.revature.planetarium.entities.Moon;
import io.restassured.RestAssured;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.UUID;

public class MoonTests {
    private static String planetarium;
    private static String planetariumCookie;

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

        planetariumCookie = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post("/login")
                .then()
                .log().ifValidationFails(LogDetail.BODY)
                .statusCode(200)
                .extract()
                .cookie("JSESSIONID");
    }

    @Test
    public void createMoonNoImageData() {
        Moon moon = new Moon(0, generateRandomMoonName(), 1);

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .contentType(ContentType.JSON)
                .body(moon)
                .when()
                .post(planetarium + "/planet/1/moon")
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.CREATED.code);
    }

    @ParameterizedTest
    @CsvSource({"valid_photo.jpeg", "valid_icon.png", "tiger.jpg"})
    public void createMoonValidImageData(String filename) throws IOException {
        byte[] rawImageBytes = loadTestImage(filename);

        Moon moon = new Moon(0, generateRandomMoonName(), 1, rawImageBytes);

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .contentType(ContentType.JSON)
                .body(moon)
                .when()
                .post(planetarium + "/planet/1/moon")
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.CREATED.code);
    }

    @ParameterizedTest
    @CsvSource({"animated.gif", "document.txt", "fake_image.jpeg"})
    public void createMoonInvalidImageData(String filename) throws IOException {
        byte[] rawImageBytes = loadTestImage(filename);

        Moon moon = new Moon(0, generateRandomMoonName(), 1, rawImageBytes);

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .contentType(ContentType.JSON)
                .body(moon)
                .when()
                .post(planetarium + "/planet/1/moon")
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.BAD_REQUEST.code);
    }

    @Test
    public void createMoonInvalidMoonName() {
        Moon moon = new Moon(1, "", 1);

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .contentType(ContentType.JSON)
                .body(moon)
                .when()
                .post(planetarium + "/planet/1/moon")
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.BAD_REQUEST.code);
    }

    @Test
    public void createMoonInvalidPlanetId() {
        Moon moon = new Moon(0, generateRandomMoonName(), 1000);

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .contentType(ContentType.JSON)
                .body(moon)
                .when()
                .post(planetarium + "/planet/1000/moon")
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.BAD_REQUEST.code);
    }

    @Test
    public void createMoonUnauthenticated() {
        Moon moon = new Moon(0, generateRandomMoonName(), 1);

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(moon)
                .when()
                .post(planetarium + "/planet/1/moon")
                .then()
                .statusCode(StatusCode.UNAUTHORIZED.code)
                .contentType(ContentType.HTML);
    }

    @Test
    public void createMoonValidName() {
        String uniqueMoonName = generateRandomMoonName();
        Moon moon = new Moon(0, uniqueMoonName, 1);

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .contentType(ContentType.JSON)
                .body(moon)
                .when()
                .post(planetarium + "/planet/1/moon")
                .then()
                .statusCode(StatusCode.CREATED.code);

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .when()
                .delete(planetarium + "/moon/" + uniqueMoonName)
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.NO_CONTENT.code);
    }

    @ParameterizedTest
    @CsvSource({"1000", "invalid_id", "NonExistentMoon"})
    public void deleteMoonDoesNotExist(String invalidId) {
        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .when()
                .delete(planetarium + "/moon/" + invalidId)
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.BAD_REQUEST.code);
    }

    @Test
    public void deleteMoonNotOwnedByUser() {
        String randomUser = "User_" + UUID.randomUUID().toString().substring(0, 8);
        Map<String, String> randomUserCredentials = Map.of("username", randomUser, "password", "Password123");

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(randomUserCredentials)
                .when()
                .post("/register")
                .then()
                .statusCode(StatusCode.CREATED.code);

        ExtractableResponse<Response> randomUserLoginResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(randomUserCredentials)
                .when()
                .post("/login")
                .then()
                .statusCode(StatusCode.OK.code)
                .extract();

        String loginCookie = randomUserLoginResponse.cookie("JSESSIONID");
        int otherUserId = randomUserLoginResponse.path("id");

        String otherPlanetName = "Planet_" + UUID.randomUUID().toString().substring(0, 8);
        RestAssured.given()
                .cookie("JSESSIONID", loginCookie)
                .contentType(ContentType.JSON)
                .body(Map.of("planetName", otherPlanetName, "ownerId", otherUserId))
                .when()
                .post(planetarium + "/user/" + otherUserId + "/planet")
                .then()
                .statusCode(StatusCode.CREATED.code);

        int otherPlanetId = RestAssured.given()
                .cookie("JSESSIONID", loginCookie)
                .when()
                .get(planetarium + "/user/" + otherUserId + "/planet")
                .then()
                .statusCode(StatusCode.OK.code)
                .extract()
                .path("[0].planetId");

        String otherMoonName = generateRandomMoonName();
        Moon otherMoon = new Moon(0, otherMoonName, otherPlanetId);

        RestAssured.given()
                .cookie("JSESSIONID", loginCookie)
                .contentType(ContentType.JSON)
                .body(otherMoon)
                .when()
                .post(planetarium + "/planet/" + otherPlanetId + "/moon")
                .then()
                .statusCode(StatusCode.CREATED.code);

        RestAssured.given()
                .cookie("JSESSIONID", planetariumCookie)
                .when()
                .delete(planetarium + "/moon/" + otherMoonName)
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.BAD_REQUEST.code);
    }

    @Test
    public void deleteMoonUnauthenticated() {
        RestAssured.given()
                .when()
                .delete(planetarium + "/moon/Titan")
                .then()
                .statusCode(StatusCode.UNAUTHORIZED.code)
                .contentType(ContentType.HTML);
    }

    private byte[] loadTestImage(String filename) throws IOException {
        try (InputStream image = MoonTests.class.getResourceAsStream("/images/" + filename)) {
            Assertions.assertNotNull(image, "Missing test image: " + filename);
            return image.readAllBytes();
        }
    }

    private String generateRandomMoonName() {
        return "Moon_" + UUID.randomUUID().toString().substring(0, 8);
    }
}