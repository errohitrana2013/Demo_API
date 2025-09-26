package tests;

import base.BaseTest;
import api.UserAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserAPITest extends BaseTest {

    UserAPI userAPI = new UserAPI();

    @Test
    public void testGetUser() {
        Response response = userAPI.getUserById(101);
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.getBody().asString().contains("John"));
    }

    @Test
    public void testCreateUser() {
        String payload = "{ \"name\": \"Alice\", \"email\": \"alice@example.com\" }";
        Response response = userAPI.createUser(payload);
        Assert.assertEquals(response.getStatusCode(), 201);
    }
}
