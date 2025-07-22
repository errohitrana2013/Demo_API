package Api;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LoginAPITest {

	@Test(description ="Verify id login API is working...")
	public void loginTest(){
		RestAssured.baseURI="http://64.227.160.186:8080";
		RequestSpecification x=RestAssured.given();
		RequestSpecification y=x.header("content-Type","application/json");
		RequestSpecification z=y.body("{\"username\":\"er.rohitrana2013@gmail.com\",\"password\":\"!@Rahul123\"}");
		Response res=z.post("/api/auth/login");
		System.out.println(res.asPrettyString());

		Assert.assertEquals(res.getStatusCode(), 200);
	}
	
	@Test(description ="Optimized Verify id login API is working...")
	public void loginTest1(){
		
		Response res=RestAssured.given()
				.baseUri("http://64.227.160.186:8080")
				.header("content-Type","application/json")
				.body("{\"username\":\"er.rohitrana2013@gmail.com\",\"password\":\"!@Rahul123\"}")
				.post("/api/auth/login");
		
		System.out.println(res.asPrettyString());

		Assert.assertEquals(res.getStatusCode(), 200);
	}
}
