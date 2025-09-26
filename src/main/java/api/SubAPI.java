package api;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import io.restassured.specification.RequestSpecification;
import utils.RequestSpecBuilderUtil;

public class SubAPI {
    RequestSpecification reqSpec = RequestSpecBuilderUtil.getRequestSpec();

    public Response getUserPosts(int userId) {
        return given()
                .spec(reqSpec)
                .pathParam("userId", userId)
                .when()
                .get("/users/{userId}/posts");
    }
}
