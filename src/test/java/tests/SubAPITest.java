package tests;

import base.BaseTest;
import api.SubAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SubAPITest extends BaseTest {

    SubAPI subAPI = new SubAPI();

    @Test
    public void testGetUserPosts() {
        Response response = subAPI.getUserPosts(101);
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.getBody().asString().contains("posts"));
    }
}
