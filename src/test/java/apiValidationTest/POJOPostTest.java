package apiValidationTest;


	
	import io.restassured.RestAssured;
	import io.restassured.http.ContentType;
	import pojo.User;
	import pojo.UserResponse;
	import org.testng.annotations.Test;

	import static io.restassured.RestAssured.*;
	import static org.hamcrest.Matchers.*;

	public class POJOPostTest {

	    @Test
	    public void createUserUsingPOJO() {

	        RestAssured.baseURI = "https://reqres.in";

	        // Step 1: Creates POJO object,Here, we are creating a Java object using our User POJO class.
	        User user = new User("Ajay", "QA Engineer"); //JAVA -> JSON 

	        // Step 2: API call with headers + POJO body
	        UserResponse response = //response stores API response data
	            given()
	                .header("Content-Type", "application/json")
	                .header("x-api-key", "reqres_dfb885e240a04999a4bc1f4e85a450c7")
	                .contentType(ContentType.JSON)
	                .body(user) //This is where serialization happens.
	               /* "We have created a Java object containing the name Ajay and job QA Engineer. "
	                + "When we pass this object to the .body() method, "
	                + "Rest Assured converts the Java object into JSON format and sends it to the server."*/
	            .when()
	                .post("/api/users")
	            .then()
	                .statusCode(201)
	                .extract()
	                .as(UserResponse.class); //JSON -> JAVA 
	        
	        /*"After sending the POST request, the server sends the response in JSON format. 
	         * We want to access the response values using Java.
	        So, we use .extract() to extract the API response and .as(UserResponse.class) 
			to convert the JSON response into a Java object of UserResponse class.*/

	        // Step 3: Print response values
	        System.out.println("ID: " + response.getId());
	        System.out.println("Created At: " + response.getCreatedAt());

	        // Step 4: Assertions (optional)
	        assert response.getName().equals("Ajay");
	        assert response.getJob().equals("QA Engineer");
	    }
	}


