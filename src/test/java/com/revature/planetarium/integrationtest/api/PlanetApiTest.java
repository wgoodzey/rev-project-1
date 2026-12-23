package com.revature.planetarium.integrationtest.api;

import com.revature.planetarium.Main;
import com.revature.planetarium.entities.Planet;
import com.revature.planetarium.exceptions.ConfigurationFail;
import io.javalin.Javalin;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class PlanetApiTest {

    static String URI = "http://localhost:8080/";
    String sessionId;

    private static Javalin app;

    @BeforeAll
    static void setup(){
//        Main.main(new String[]{
//                "--database-url", "jdbc:sqlite:planetarium.db",
//                "--planetarium-url", "localhost:8080",
//                "--environment", "test"
//        });

        try {
            app = Main.createApp(new String[]{
                    "--database-url", "jdbc:sqlite:planetarium.db",
                    "--planetarium-url", "localhost:8080",
                    "--environment", "test"
            });
            app.start(8080);
        } catch (ConfigurationFail e) {
            throw new RuntimeException(e);
        }

        RestAssured.baseURI = URI;
        when().post("/reset");
    }

    @BeforeEach
    void setupEach(){
        String loginBody = "{\"username\":\"Batman\",\"password\":\"Iamthenight1939\"}";
        var cookies = given().body(loginBody).when().post("/login").cookies();
        sessionId = cookies.get("JSESSIONID");
    }

    @AfterEach
    void tearDownEach() {
        when().post("/logout");
        when().post("/reset");
    }

    @AfterAll
    static void tearDown(){
        app.stop();
    }


    @ParameterizedTest
    @CsvSource({
            "j, 201", // Min length name
            "Happy planet long name-55_281A, 201", // Max length Name
            "'', 400", // Too small name
            "Sad planet name too long 123456, 400", // Too large name
            "Mars, 400" // Non-unique name
    })
    void CreatePlanetNameTest(String planetName, int expectedStatus){
        Planet planet = new Planet(5, planetName, 1);
        given()
                .contentType(ContentType.JSON)
                .body(planet)
                .cookie("JSESSIONID", sessionId)
            .when()
                .post("/planetarium/user/1/planet")
            .then()
                .statusCode(expectedStatus);

    }

    @ParameterizedTest
    @CsvSource({
            "valid_photo.jpeg, 201",
            "valid_icon.png, 201",
            "document.txt, 400",
            "animated.gif, 400",
    })
    void CreatePlanetImageTest(String imageFile, int expectedStatus) {
        Path imagePath = Path.of("src/test/resources/images/" + imageFile);
        try {
            byte[] imageBytes = Files.readAllBytes(imagePath);
            Planet planet = new Planet(5, "planetName", 1, imageBytes);
            given()
                    .contentType(ContentType.JSON)
                    .body(planet)
                    .cookie("JSESSIONID", sessionId)
                    .when()
                    .post("/planetarium/user/1/planet")
                    .then()
                    .statusCode(expectedStatus);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @ParameterizedTest
    @CsvSource({
            // All ids are compared to logged in session id
            //Tests with invalid agains real user
            "1, 1, 201", // Valid planet and request id
            "1, 2, 400", // Valid planet id and invalid request id
            "2, 1, 400", // Invalid planet id and valid request id
            "2, 2, 400", // Invalid planet and request id
            //Tests with invalid compared with a user who doesnt exist
            "1, 3, 400", // Valid planet id and invalid request id
            "3, 1, 400", // Invalid planet id and valid request id
            "3, 3, 400", // Invalid planet and request id
    })
    void CreatePlanetIdTest(int planetOwner, int requestId, int expectedStatus){
        Planet planet = new Planet(planetOwner, "planetName", 1);
        given()
                .contentType(ContentType.JSON)
                .body(planet)
                .cookie("JSESSIONID", sessionId)
                .when()
                .post("/planetarium/user/" + requestId + "/planet")
                .then()
                .statusCode(expectedStatus);

    }
}
