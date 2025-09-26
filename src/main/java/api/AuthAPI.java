package api;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import io.restassured.specification.RequestSpecification;
import utils.RequestSpecBuilderUtil;

public class AuthAPI {
    RequestSpecification reqSpec = RequestSpecBuilderUtil.getRequestSpec();

    public Response login(String body) {
        return given()
                .spec(reqSpec)
                .body(body)
                .when()
                .post("/auth/login");
    }
}
/***
public class AuthAPI {

    private String baseUri;
    private String authEndpoint;
    private String bookingEndPoint;
    private String createBody;
    private String updateBody;
    private String editBody;
    private RequestSpecification requestSpec;
    private String token;
    private int createdId;

    @BeforeClass
    public void setup() {
        // Centralized config
        baseUri = "https://restful-booker.herokuapp.com";
        authEndpoint = "/auth";
        bookingEndPoint = "/booking";

        requestSpec = RestAssured.given()
                .baseUri(baseUri)
                .header("Content-Type", "application/json");
        createBody= """
				{
						"firstname": "Happy",
						"lastname": "Brown1",
						"totalprice": 112,
						"depositpaid": true,
						"bookingdates": {
							"checkin": "2025-08-23",
							"checkout": "2025-08-25"
						},
						"additionalneeds": "Breakfast"
				}""";
        updateBody= """
				{
						"firstname": "Rohit",
						"lastname": "Brown",
						"totalprice": 115,
						"depositpaid": true,
						"bookingdates": {
							"checkin": "2025-08-25",
							"checkout": "2025-08-28"
						},
						"additionalneeds": "Breakfast"
				}""";
        
        editBody= """
				{
						"firstname": "dippika",
						"lastname": "Brown"
				}""";
    }

    private Response getAuth(String username, String password) {
        LoginRequest payload = new LoginRequest(username, password);

        return requestSpec
                .body(payload)
                .when()
                .post(authEndpoint);
    }

    private Response getBooking(int id) {
        return requestSpec
                .when()
                .get(bookingEndPoint + "/" + id); // ✅ should be GET
    }
    private Response createBooking() {
        return requestSpec
        		.body(createBody)
                .when()
                .post(bookingEndPoint); // ✅ should be GET
    }
    private Response updateBooking(int bookingId, String token) {

        return requestSpec
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)   // ✅ Auth token
                .body(updateBody)
                .when()
                .put(bookingEndPoint + "/" + bookingId);
    }
    private Response editBooking(int bookingId, String token) {

        return requestSpec
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)   // ✅ Auth token
                .body(editBody)
                .when()
                .patch(bookingEndPoint + "/" + bookingId);
    }
    private Response deleteBooking(int bookingId, String token) {

        return requestSpec
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)   
                .when()
                .delete(bookingEndPoint + "/" + bookingId);
    }
   @Test(description = "Get the auth token", priority=0)
    public void testValidLogin_Get_Auth() {
        Response response = getAuth("admin", "password123");
        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200, "Status code mismatch!");
        Assert.assertNotNull(response.jsonPath().getString("token"), "Token not found in response!");
        token=response.jsonPath().getString("token");
    }

  //  @Test(description = "Invalid login should return 200 with error body")
    public void testInvalidLogin() {
        Response response = getAuth("wrongUser", "wrongPass");
        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200, "Status code mismatch!");
        Assert.assertTrue(response.asString().contains("Bad credentials"), "Expected error message not found!");
    }

    //@Test(description = "Get the booking details")
    public void testGetBookingDetails() {
        Response response = getBooking(1);
        System.out.println(response.asPrettyString());
        System.out.println(response.getTime());
        Assert.assertEquals(response.getStatusCode(), 200, "Status code mismatch!");

        // ✅ Validate key fields instead of entire body
        Assert.assertEquals(response.jsonPath().getString("firstname"), "James", "Firstname mismatch");
        Assert.assertEquals(response.jsonPath().getString("lastname"), "Brown", "Lastname mismatch");
        Assert.assertTrue(response.getTime() < 5000, "Response took longer than 5 seconds!");
    }
    @Test(description = "Create a booking", priority=1)
    public void testCreateBooking() {
        Response response = createBooking();
        System.out.println(response.asPrettyString());
        System.out.println(response.getTime());
        Assert.assertEquals(response.getStatusCode(), 200, "Status code mismatch!");

        // ✅ Validate key fields instead of entire body
        Assert.assertEquals(response.jsonPath().getString("booking.firstname"), "Happy", "Firstname mismatch");
        Assert.assertEquals(response.jsonPath().getString("booking.lastname"), "Brown1", "Lastname mismatch");
        Assert.assertTrue(response.getTime() < 3000, "Response took longer than 5 seconds!");
        createdId=response.jsonPath().getInt("bookingid");
    }
    
    @Test(description = "Update a booking",priority=2)
    public void testUpdateBooking() {
    	System.out.println(" CreatedId = "+createdId+" || Token = "+token);
        Response response = updateBooking(createdId,token);
        System.out.println(response.asPrettyString());
        System.out.println(response.getTime());
        Assert.assertEquals(response.getStatusCode(), 200, "Status code mismatch!");

        // ✅ Validate key fields instead of entire body
        Assert.assertEquals(response.jsonPath().getString("firstname"), "Rohit", "Firstname mismatch");
        Assert.assertEquals(response.jsonPath().getString("lastname"), "Brown", "Lastname mismatch");
        Assert.assertTrue(response.getTime() < 3000, "Response took longer than 5 seconds!");
    }
    @Test(description = "Edit a booking",priority=3)
    public void testEditBooking() {
    	System.out.println(" CreatedId = "+createdId+" || Token = "+token);
        Response response = editBooking(createdId,token);
        System.out.println(response.asPrettyString());
        System.out.println(response.getTime());
        Assert.assertEquals(response.getStatusCode(), 200, "Status code mismatch!");

        // ✅ Validate key fields instead of entire body
        Assert.assertEquals(response.jsonPath().getString("firstname"), "dippika", "Firstname mismatch");
        Assert.assertEquals(response.jsonPath().getString("lastname"), "Brown", "Lastname mismatch");
        Assert.assertTrue(response.getTime() < 3000, "Response took longer than 5 seconds!");
    }@Test(description = "Edit a booking",priority=4)
    public void testDeleteBooking() {
    	System.out.println(" CreatedId = "+createdId+" || Token = "+token);
        Response response = deleteBooking(createdId,token);
        System.out.println(response.getTime());
        Assert.assertEquals(response.getStatusCode(), 201, "Status code mismatch!");
    }
}
***/
