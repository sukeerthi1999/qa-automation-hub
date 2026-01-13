package tests;

import api.GetUsersTest;
import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class UiApiIntegrationTest extends BaseTest {

    @Test
    public void apiAndUiFlow() {

        RestAssured.baseURI = ConfigReader.get("apiBaseUrl");

        Response response =
                RestAssured
                        .given()
                        .when()
                        .get("/users?page=2");

        String email =
                response.jsonPath().getString("data[0].email");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        System.out.println("User fetched from API: " + email);
    }
}
