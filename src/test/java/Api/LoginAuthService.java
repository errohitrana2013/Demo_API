package Api;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.AuthService;
import io.restassured.response.Response;
import models.Request.LoginRequest;
import models.response.LoginResponse;

public class LoginAuthService {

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
