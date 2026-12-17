package com.revature.planetarium.integrationtest.api;

import com.revature.planetarium.entities.Moon;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static com.revature.planetarium.utility.PlanetariumSetup.moonDao;

public class MoonTests {
    private static String planetarium;
    private static String cookie;

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "http://localhost:8080";

        planetarium = "/planetarium";
    }

    @BeforeEach
    public void login() {
        Map<String, String> credentials = Map.of("username", "Batman", "password", "Iamthenight1939");

        cookie = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post("/login")
                .then()
                .log().ifValidationFails(io.restassured.filter.log.LogDetail.BODY)
                .statusCode(200)
                .extract()
                .cookie("JSESSIONID");
    }

    @Test
    public void createMoonNoImageData() {
        Moon moon = new Moon(1, generateRandomMoonName(), 1);

        RestAssured.given()
                .cookie("JSESSIONID", cookie)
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
        byte[] rawImageBytes;

        try (InputStream image = MoonTests.class.getResourceAsStream("/images/" + filename)) {
            Assertions.assertNotNull(image, "Missing test image: " + filename);
            rawImageBytes = image.readAllBytes();
        }

        Moon moon = new Moon(1, generateRandomMoonName(), 1, rawImageBytes);

        RestAssured.given()
                .cookie("JSESSIONID", cookie)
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
        byte[] rawImageBytes;

        try (InputStream image = MoonTests.class.getResourceAsStream("/images/" + filename)) {
            Assertions.assertNotNull(image, "Missing test image: " + filename);
            rawImageBytes = image.readAllBytes();
        }

        Moon moon = new Moon(1, generateRandomMoonName(), 1, rawImageBytes);

        RestAssured.given()
                .cookie("JSESSIONID", cookie)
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
                .cookie("JSESSIONID", cookie)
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
        Moon moon = new Moon(1, generateRandomMoonName(), 1000);

        RestAssured.given()
                .cookie("JSESSIONID", cookie)
                .contentType(ContentType.JSON)
                .body(moon)
                .when()
                .post(planetarium + "/planet/1/moon")
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.BAD_REQUEST.code);
    }

    @Test
    @Disabled("Doesn't work yet")
    public void deleteMoonValidId() {
        Moon createdMoon = new Moon(1, generateRandomMoonName(), 1);

        int createdMoonId = createdMoon.getMoonId();

        RestAssured.given()
                .cookie("JSESSIONID", cookie)
                .when()
                .delete(planetarium + "/moon/" + createdMoonId)
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.NO_CONTENT.code);
    }

    @Test
    public void deleteMoonDoesNotExist() {
        RestAssured.given()
                .cookie("JSESSIONID", cookie)
                .when()
                .delete(planetarium + "/moon/1000")
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.BAD_REQUEST.code);
    }

    @Test
    public void deleteMoonInvalidId() {
        RestAssured.given()
                .cookie("JSESSIONID", cookie)
                .when()
                .delete(planetarium + "/moon/invalid_id")
                .then()
                .log().ifValidationFails()
                .statusCode(StatusCode.BAD_REQUEST.code);
    }

    private String generateRandomMoonName() {
        return "Moon_" + UUID.randomUUID().toString().substring(0, 8);
    }
}
