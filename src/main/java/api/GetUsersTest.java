package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigReader;

public class GetUsersTest {

    @Test
    public void validateUsersApi() {

        RestAssured.baseURI = ConfigReader.get("apiBaseUrl");

        Response response =
                RestAssured
                        .given()
                        .when()
                        .get("/users?page=2");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.getBody().asString().contains("email"));
    }
}
