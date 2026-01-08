package restassured.basics;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

import static io.restassured.RestAssured.*;

/**
 * FILE UPLOAD & DOWNLOAD - Multipart, File operations
 */
public class FileUploadDownload {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://postman-echo.com";
    }

    @Test
    public void uploadFile() {
        File file = new File("src/test/resources/test.txt");

        given()
            .multiPart("file", file)
        .when()
            .post("/post")
        .then()
            .statusCode(200)
            .log().body();
    }

    @Test
    public void uploadMultipleFiles() {
        File file1 = new File("src/test/resources/file1.txt");
        File file2 = new File("src/test/resources/file2.txt");

        given()
            .multiPart("file1", file1)
            .multiPart("file2", file2)
        .when()
            .post("/post")
        .then()
            .statusCode(200);
    }

    @Test
    public void uploadWithFormData() {
        File file = new File("src/test/resources/test.txt");

        given()
            .multiPart("file", file)
            .formParam("name", "testfile")
            .formParam("description", "test description")
        .when()
            .post("/post")
        .then()
            .statusCode(200);
    }

    @Test
    public void uploadWithContentType() {
        File file = new File("src/test/resources/test.json");

        given()
            .multiPart("file", file, "application/json")
        .when()
            .post("/post")
        .then()
            .statusCode(200);
    }

    @Test
    public void downloadFile() throws Exception {
        InputStream inputStream = given()
        .when()
            .get("/get")
        .then()
            .statusCode(200)
            .extract().asInputStream();

        FileOutputStream outputStream = new FileOutputStream("downloaded.txt");
        byte[] buffer = new byte[1024];
        int bytesRead;
        while ((bytesRead = inputStream.read(buffer)) != -1) {
            outputStream.write(buffer, 0, bytesRead);
        }
        outputStream.close();
        inputStream.close();

        System.out.println("File downloaded");
    }

    @Test
    public void downloadAsByteArray() {
        byte[] bytes = given()
        .when()
            .get("/get")
        .then()
            .statusCode(200)
            .extract().asByteArray();

        System.out.println("Downloaded bytes: " + bytes.length);
    }
}
