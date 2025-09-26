package tests;

import base.BaseTest;
import api.AuthAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthAPITest extends BaseTest {

    AuthAPI authAPI = new AuthAPI();

    @Test
    public void testLogin() {
        String payload = "{ \"username\": \"user1\", \"password\": \"pass123\" }";
        Response response = authAPI.login(payload);
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.getBody().asString().contains("token"));
    }
}

