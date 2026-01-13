package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class APITest {

    @Test
    public void getUsersApiTest() {

        // Use a Cloudflare-free API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        Response response =
                RestAssured
                        .given()
                        .header("User-Agent", "Mozilla/5.0")
                        .when()
                        .get("/users/1")  // Get first user
                        .then()
                        .extract()
                        .response();

        // Check status code
        Assert.assertEquals(response.getStatusCode(), 200);

        // Extract and verify the email of the user
        String email = response.jsonPath().getString("email");
        System.out.println("Email: " + email);
        Assert.assertEquals(email, "Sincere@april.biz");
    }
}
