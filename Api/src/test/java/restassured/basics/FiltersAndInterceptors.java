package restassured.basics;

import io.restassured.RestAssured;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

/**
 * FILTERS & INTERCEPTORS - Request/Response manipulation
 */
public class FiltersAndInterceptors {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void requestLoggingFilter() {
        given()
            .filter(new RequestLoggingFilter())
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void responseLoggingFilter() {
        given()
            .filter(new ResponseLoggingFilter())
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void customFilter() {
        given()
            .filter(new CustomFilter())
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void multipleFilters() {
        given()
            .filter(new RequestLoggingFilter())
            .filter(new ResponseLoggingFilter())
            .filter(new CustomFilter())
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200);
    }

    // Custom Filter Implementation
    static class CustomFilter implements Filter {
        @Override
        public Response filter(FilterableRequestSpecification requestSpec,
                             FilterableResponseSpecification responseSpec,
                             FilterContext ctx) {
            
            // Modify request
            requestSpec.header("X-Custom-Header", "CustomValue");
            
            System.out.println("Request URI: " + requestSpec.getURI());
            
            // Execute request
            Response response = ctx.next(requestSpec, responseSpec);
            
            // Modify response
            System.out.println("Response Status: " + response.getStatusCode());
            
            return response;
        }
    }
}
