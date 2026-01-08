package restassured.basics;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

/**
 * AUTHENTICATION - Basic Auth, Bearer Token, OAuth, API Key
 */
public class AuthenticationMethods {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://postman-echo.com";
    }

    @Test
    public void basicAuth() {
        given()
            .auth().basic("postman", "password")
        .when()
            .get("/basic-auth")
        .then()
            .statusCode(200)
            .log().body();
    }

    @Test
    public void preemptiveBasicAuth() {
        given()
            .auth().preemptive().basic("postman", "password")
        .when()
            .get("/basic-auth")
        .then()
            .statusCode(200);
    }

    @Test
    public void bearerToken() {
        given()
            .auth().oauth2("your_token_here")
        .when()
            .get("/get")
        .then()
            .statusCode(200);
    }

    @Test
    public void bearerTokenUsingHeader() {
        given()
            .header("Authorization", "Bearer your_token_here")
        .when()
            .get("/get")
        .then()
            .statusCode(200);
    }

    @Test
    public void apiKeyInHeader() {
        given()
            .header("X-API-Key", "your_api_key")
        .when()
            .get("/get")
        .then()
            .statusCode(200);
    }

    @Test
    public void apiKeyInQueryParam() {
        given()
            .queryParam("api_key", "your_api_key")
        .when()
            .get("/get")
        .then()
            .statusCode(200);
    }

    @Test
    public void oauth1() {
        given()
            .auth().oauth("consumerKey", "consumerSecret", "accessToken", "tokenSecret")
        .when()
            .get("/oauth1")
        .then()
            .statusCode(200);
    }

    @Test
    public void digestAuth() {
        given()
            .auth().digest("username", "password")
        .when()
            .get("/digest-auth")
        .then()
            .statusCode(200);
    }
}
