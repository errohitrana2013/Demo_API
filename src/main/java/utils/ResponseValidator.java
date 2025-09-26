package utils;
import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {
    public static void validateStatusCode(Response response, int expectedCode) {
        Assert.assertEquals(response.getStatusCode(), expectedCode);
    }
    public static void validateBodyContains(Response response, String expectedText) {
        Assert.assertTrue(response.getBody().asString().contains(expectedText));
    }
}