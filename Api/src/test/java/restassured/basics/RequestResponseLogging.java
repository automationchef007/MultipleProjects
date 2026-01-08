package restassured.basics;

import io.restassured.RestAssured;
import io.restassured.filter.log.LogDetail;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

/**
 * LOGGING - Request & Response logging options
 */
public class RequestResponseLogging {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void logAll() {
        given()
            .log().all()
        .when()
            .get("/posts/1")
        .then()
            .log().all()
            .statusCode(200);
    }

    @Test
    public void logBody() {
        given()
            .log().body()
        .when()
            .get("/posts/1")
        .then()
            .log().body()
            .statusCode(200);
    }

    @Test
    public void logHeaders() {
        given()
            .log().headers()
        .when()
            .get("/posts/1")
        .then()
            .log().headers()
            .statusCode(200);
    }

    @Test
    public void logIfValidationFails() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .log().ifValidationFails()
            .statusCode(200);
    }

    @Test
    public void logStatus() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .log().status()
            .statusCode(200);
    }

    @Test
    public void logCookies() {
        given()
            .log().cookies()
        .when()
            .get("/posts/1")
        .then()
            .log().cookies()
            .statusCode(200);
    }

    @Test
    public void logParams() {
        given()
            .queryParam("userId", 1)
            .log().params()
        .when()
            .get("/posts")
        .then()
            .statusCode(200);
    }

    @Test
    public void logMethod() {
        given()
            .log().method()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void logUri() {
        given()
            .log().uri()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void logIfError() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .log().ifError()
            .statusCode(200);
    }
}
