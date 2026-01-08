package restassured.basics;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

/**
 * BASIC REQUESTS - GET, POST, PUT, PATCH, DELETE
 */
public class BasicRequests {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void simpleGetRequest() {
        given()
            .when()
                .get("/posts/1")
            .then()
                .statusCode(200)
                .log().body();
    }

    @Test
    public void getRequestWithResponse() {
        Response response = get("/posts/1");
        
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Body: " + response.getBody().asString());
    }

    @Test
    public void postRequest() {
        String requestBody = "{\n" +
            "  \"title\": \"foo\",\n" +
            "  \"body\": \"bar\",\n" +
            "  \"userId\": 1\n" +
            "}";

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .log().body();
    }

    @Test
    public void putRequest() {
        String requestBody = "{\n" +
            "  \"id\": 1,\n" +
            "  \"title\": \"updated title\",\n" +
            "  \"body\": \"updated body\",\n" +
            "  \"userId\": 1\n" +
            "}";

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
        .when()
            .put("/posts/1")
        .then()
            .statusCode(200)
            .log().body();
    }

    @Test
    public void patchRequest() {
        String requestBody = "{\n" +
            "  \"title\": \"patched title\"\n" +
            "}";

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
        .when()
            .patch("/posts/1")
        .then()
            .statusCode(200)
            .log().body();
    }

    @Test
    public void deleteRequest() {
        given()
        .when()
            .delete("/posts/1")
        .then()
            .statusCode(200)
            .log().status();
    }

    @Test
    public void getAllPosts() {
        given()
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .log().body();
    }
}
