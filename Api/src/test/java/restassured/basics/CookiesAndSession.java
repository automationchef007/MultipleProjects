package restassured.basics;

import io.restassured.RestAssured;
import io.restassured.http.Cookie;
import io.restassured.http.Cookies;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.*;

/**
 * COOKIES & SESSION - Cookie management, Session handling
 */
public class CookiesAndSession {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://postman-echo.com";
    }

    @Test
    public void sendCookie() {
        given()
            .cookie("cookieName", "cookieValue")
        .when()
            .get("/cookies")
        .then()
            .statusCode(200)
            .log().body();
    }

    @Test
    public void sendMultipleCookies() {
        given()
            .cookie("cookie1", "value1")
            .cookie("cookie2", "value2")
        .when()
            .get("/cookies")
        .then()
            .statusCode(200);
    }

    @Test
    public void sendCookieObject() {
        Cookie cookie = new Cookie.Builder("cookieName", "cookieValue")
            .setDomain("postman-echo.com")
            .setPath("/")
            .build();

        given()
            .cookie(cookie)
        .when()
            .get("/cookies")
        .then()
            .statusCode(200);
    }

    @Test
    public void extractCookies() {
        Response response = get("/cookies/set?foo=bar");
        
        Map<String, String> cookies = response.getCookies();
        String cookieValue = response.getCookie("foo");
        
        System.out.println("All cookies: " + cookies);
        System.out.println("Cookie value: " + cookieValue);
    }

    @Test
    public void extractDetailedCookies() {
        Response response = get("/cookies/set?foo=bar");
        
        Cookies cookies = response.getDetailedCookies();
        Cookie cookie = response.getDetailedCookie("foo");
        
        System.out.println("Cookie name: " + cookie.getName());
        System.out.println("Cookie value: " + cookie.getValue());
        System.out.println("Cookie domain: " + cookie.getDomain());
    }

    @Test
    public void sessionManagement() {
        String sessionId = given()
        .when()
            .get("/cookies/set?session=abc123")
        .then()
            .extract().cookie("session");

        given()
            .cookie("session", sessionId)
        .when()
            .get("/cookies")
        .then()
            .statusCode(200);
    }
}
