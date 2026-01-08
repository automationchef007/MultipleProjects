package restassured.basics;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.*;

/**
 * JSON PATH OPERATIONS - Extract, Parse, Filter JSON data
 */
public class JsonPathOperations {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void extractSingleValue() {
        JsonPath jsonPath = get("/posts/1").jsonPath();
        
        int userId = jsonPath.getInt("userId");
        String title = jsonPath.getString("title");
        
        System.out.println("UserId: " + userId);
        System.out.println("Title: " + title);
    }

    @Test
    public void extractFromArray() {
        JsonPath jsonPath = get("/posts").jsonPath();
        
        int firstUserId = jsonPath.getInt("[0].userId");
        String firstTitle = jsonPath.getString("[0].title");
        
        System.out.println("First UserId: " + firstUserId);
        System.out.println("First Title: " + firstTitle);
    }

    @Test
    public void extractList() {
        JsonPath jsonPath = get("/posts").jsonPath();
        
        List<Integer> allUserIds = jsonPath.getList("userId");
        List<String> allTitles = jsonPath.getList("title");
        
        System.out.println("Total posts: " + allUserIds.size());
        System.out.println("First 5 titles: " + allTitles.subList(0, 5));
    }

    @Test
    public void filterData() {
        JsonPath jsonPath = get("/posts").jsonPath();
        
        List<Integer> userIdOne = jsonPath.getList("findAll { it.userId == 1 }.id");
        
        System.out.println("Posts by userId 1: " + userIdOne.size());
    }

    @Test
    public void findSpecificElement() {
        JsonPath jsonPath = get("/posts").jsonPath();
        
        String title = jsonPath.getString("find { it.id == 1 }.title");
        
        System.out.println("Title of post 1: " + title);
    }

    @Test
    public void extractNestedValue() {
        Response response = get("/users/1");
        JsonPath jsonPath = response.jsonPath();
        
        String street = jsonPath.getString("address.street");
        String city = jsonPath.getString("address.city");
        
        System.out.println("Street: " + street);
        System.out.println("City: " + city);
    }

    @Test
    public void extractAllMatchingValues() {
        JsonPath jsonPath = get("/posts").jsonPath();
        
        List<String> titles = jsonPath.getList("findAll { it.userId == 1 }.title");
        
        System.out.println("Titles count: " + titles.size());
        titles.forEach(System.out::println);
    }

    @Test
    public void sumValues() {
        JsonPath jsonPath = get("/posts").jsonPath();
        
        int sum = jsonPath.getInt("userId.sum()");
        
        System.out.println("Sum of all userIds: " + sum);
    }
}
