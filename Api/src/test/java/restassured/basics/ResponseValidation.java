package restassured.basics;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

/**
 * RESPONSE VALIDATION - Status Code, Headers, Body, Time
 */
public class ResponseValidation {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void validateStatusCode() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void validateMultipleStatusCodes() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(anyOf(is(200), is(201)));
    }

    @Test
    public void validateResponseHeader() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .header("Content-Type", containsString("application/json"));
    }

    @Test
    public void validateResponseBody() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .body("userId", equalTo(1))
            .body("id", equalTo(1))
            .body("title", notNullValue());
    }

    @Test
    public void validateMultipleBodyFields() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .body("userId", equalTo(1),
                  "id", equalTo(1),
                  "title", notNullValue());
    }

    @Test
    public void validateArraySize() {
        given()
        .when()
            .get("/posts")
        .then()
            .body("size()", equalTo(100));
    }

    @Test
    public void validateArrayElement() {
        given()
        .when()
            .get("/posts")
        .then()
            .body("[0].userId", equalTo(1))
            .body("[0].id", equalTo(1));
    }

    @Test
    public void validateResponseTime() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .time(lessThan(5000L));
    }

    @Test
    public void extractResponseValues() {
        Response response = get("/posts/1");
        
        int statusCode = response.getStatusCode();
        String body = response.getBody().asString();
        String contentType = response.getHeader("Content-Type");
        long responseTime = response.getTime();
        
        System.out.println("Status: " + statusCode);
        System.out.println("Content-Type: " + contentType);
        System.out.println("Time: " + responseTime + "ms");
    }

    @Test
    public void extractJsonPath() {
        int userId = get("/posts/1").jsonPath().getInt("userId");
        String title = get("/posts/1").jsonPath().getString("title");
        
        System.out.println("UserId: " + userId);
        System.out.println("Title: " + title);
    }
}
