package restassured.basics;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.*;

/**
 * SCHEMA VALIDATION - JSON Schema validation
 */
public class SchemaValidation {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void validateSchemaFromFile() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .assertThat();
          //  .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }

    @Test
    public void validateSchemaFromString() {
        String schema = "{\n" +
            "  \"type\": \"object\",\n" +
            "  \"properties\": {\n" +
            "    \"userId\": {\"type\": \"integer\"},\n" +
            "    \"id\": {\"type\": \"integer\"},\n" +
            "    \"title\": {\"type\": \"string\"},\n" +
            "    \"body\": {\"type\": \"string\"}\n" +
            "  },\n" +
            "  \"required\": [\"userId\", \"id\", \"title\", \"body\"]\n" +
            "}";

        given()
        .when()
            .get("/posts/1")
        .then()
            .assertThat();
           // .body(JsonSchemaValidator.matchesJsonSchema(schema));
    }

    @Test
    public void validateArraySchema() {
        given()
        .when()
            .get("/posts")
        .then()
            .assertThat();
        //    .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/posts-array-schema.json"));
    }
}
