package restassured.basics;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;

/**
 * REQUEST SPECIFICATIONS - Headers, Query Params, Path Params, Form Params
 */
public class RequestSpecifications {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void singleHeader() {
        given()
            .header("Content-Type", "application/json")
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void multipleHeaders() {
        given()
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void headersUsingMap() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Accept", "application/json");

        given()
            .headers(headers)
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void queryParameter() {
        given()
            .queryParam("userId", 1)
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .log().body();
    }

    @Test
    public void multipleQueryParameters() {
        given()
            .queryParam("userId", 1)
            .queryParam("id", 1)
        .when()
            .get("/posts")
        .then()
            .statusCode(200);
    }

    @Test
    public void queryParamsUsingMap() {
        Map<String, Object> params = new HashMap<>();
        params.put("userId", 1);
        params.put("id", 1);

        given()
            .queryParams(params)
        .when()
            .get("/posts")
        .then()
            .statusCode(200);
    }

    @Test
    public void pathParameter() {
        given()
            .pathParam("id", 1)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(200);
    }

    @Test
    public void multiplePathParameters() {
        given()
            .pathParam("resource", "posts")
            .pathParam("id", 1)
        .when()
            .get("/{resource}/{id}")
        .then()
            .statusCode(200);
    }

    @Test
    public void formParameters() {
        given()
            .formParam("title", "foo")
            .formParam("body", "bar")
        .when()
            .post("/posts")
        .then()
            .statusCode(201);
    }
}
