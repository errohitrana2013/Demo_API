package api;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import io.restassured.specification.RequestSpecification;
import utils.RequestSpecBuilderUtil;

public class UserAPI {
    RequestSpecification reqSpec = RequestSpecBuilderUtil.getRequestSpec();

    public Response getUserById(int id) {
        return given()
                .spec(reqSpec)
                .pathParam("id", id)
                .when()
                .get("/users/{id}");
    }

    public Response createUser(String body) {
        return given()
                .spec(reqSpec)
                .body(body)
                .when()
                .post("/users");
    }
}
/***
public class UserAPI {

	@Test(description ="Optimized Verify id login API is working...")
	public void loginTest1(){
		LoginRequest loginRequest=new LoginRequest("er.rohitrana2013@gmail.com","!@Rahul123");

		AuthService authService=new AuthService();;
		Response res=authService.login(loginRequest);
		LoginResponse loginResponse=res.as(LoginResponse.class);
		//		System.out.println(res.asPrettyString());
		System.out.println(loginResponse.getToken());

		Assert.assertEquals(res.getStatusCode(), 200);
	}
}
**/