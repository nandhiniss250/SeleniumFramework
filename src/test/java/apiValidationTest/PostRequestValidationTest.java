package apiValidationTest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static  io.restassured.RestAssured.*;
import static  org.hamcrest.Matchers.*;

public class PostRequestValidationTest {
	
	@Test
	public void createnewuserTest() {
		//Base URI
		RestAssured.baseURI="https://reqres.in/";
		//Request body
		String requestBody = "{\n" +
                "    \"name\": \"Ajay\",\n" +
                "    \"job\": \"QA Engineer\"\n" +
                "}";
		//String requestBody = "{\"name\":\"Ajay\",\"job\":\"QA Engineer\"}";
		//API Request
		given()
		.header("Content-Type","application/json")
		.header("x-api-key","free_user_3MP89cxNO9DPcwdnhSD5FZFk39v")
		.body(requestBody)
		
		.when()
		.post("/api/users")
		
		.then()
		.log().all()   // prints response in console
        .statusCode(201)
        .body("name", equalTo("Ajay"))
        .body("job", equalTo("QA Engineer"))
        .body("id", notNullValue())
        .body("createdAt", notNullValue());

				
	}

}
