package restassured.basics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

/**
 * SERIALIZATION & DESERIALIZATION - POJO to JSON and JSON to POJO
 */
public class SerializationDeserialization {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void serializePOJO() {
        Post post = new Post();
        post.setTitle("foo");
        post.setBody("bar");
        post.setUserId(1);

        given()
            .contentType("application/json")
            .body(post)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .log().body();
    }

    @Test
    public void deserializeJSON() {
        Post post = get("/posts/1").as(Post.class);
        
        System.out.println("UserId: " + post.getUserId());
        System.out.println("Title: " + post.getTitle());
        System.out.println("Body: " + post.getBody());
    }

    @Test
    public void deserializeArray() {
        Post[] posts = get("/posts").as(Post[].class);
        
        System.out.println("Total posts: " + posts.length);
        System.out.println("First post title: " + posts[0].getTitle());
    }

    @Test
    public void updateUsingPOJO() {
        Post post = new Post();
        post.setId(1);
        post.setTitle("updated title");
        post.setBody("updated body");
        post.setUserId(1);

        given()
            .contentType("application/json")
            .body(post)
        .when()
            .put("/posts/1")
        .then()
            .statusCode(200);
    }

    // POJO Class
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Post {
        private int id;
        private String title;
        private String body;
        private int userId;

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        
        public String getBody() { return body; }
        public void setBody(String body) { this.body = body; }
        
        public int getUserId() { return userId; }
        public void setUserId(int userId) { this.userId = userId; }
    }
}
