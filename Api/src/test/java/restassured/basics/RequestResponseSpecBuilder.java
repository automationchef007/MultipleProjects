package restassured.basics;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

/**
 * REQUEST & RESPONSE SPEC BUILDER - Reusable specifications
 */
public class RequestResponseSpecBuilder {

    RequestSpecification requestSpec;
    ResponseSpecification responseSpec;

    @BeforeClass
    public void setup() {
        requestSpec = new RequestSpecBuilder()
            .setBaseUri("https://jsonplaceholder.typicode.com")
            .setContentType("application/json")
            .addHeader("Accept", "application/json")
            .build();

        responseSpec = new ResponseSpecBuilder()
            .expectStatusCode(200)
            .expectContentType("application/json")
            .expectResponseTime(lessThan(5000L))
            .build();
    }

    @Test
    public void useRequestSpec() {
        given()
            .spec(requestSpec)
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void useResponseSpec() {
        given()
            .spec(requestSpec)
        .when()
            .get("/posts/1")
        .then()
            .spec(responseSpec);
    }

    @Test
    public void useBothSpecs() {
        given()
            .spec(requestSpec)
        .when()
            .get("/posts/1")
        .then()
            .spec(responseSpec)
            .body("userId", equalTo(1));
    }

    @Test
    public void overrideRequestSpec() {
        given()
            .spec(requestSpec)
            .queryParam("userId", 1)
        .when()
            .get("/posts")
        .then()
            .spec(responseSpec);
    }

    @Test
    public void staticRequestSpec() {
        RestAssured.requestSpecification = requestSpec;
        RestAssured.responseSpecification = responseSpec;

        get("/posts/1");
    }
}
