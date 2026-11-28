package apiValidationTest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

import static  io.restassured.RestAssured.*;
import static  org.hamcrest.Matchers.*;

import io.restassured.response.Response;

public class GetRequestValidation {
	
	@Test
	public void getproductlistTest() {
		RestAssured.baseURI="https://fakestoreapi.com";
		
		given()
		.header("Accept","application/json")
		.when()
		.get("/products")
		.then()
		.statusCode(200)
		.time(lessThan(5000L))
		.body("[0].title", notNullValue())//validate first product has a title
		.body("title", everyItem(not(emptyString())))
		.body("[0].title",containsString("Fjallraven"))
		.body("[0].id", equalTo(1))
		.body("[0].description",containsString("Your perfect pack for everyday"))
		.body("[0].price",equalTo(109.95f))
		.body("[0].rating.rate", equalTo(3.9f))
		.body("[0].rating.count", equalTo(120))
		//Validate rating is btw 0 and 5
		//.body("rating.rate", everyItem(greaterThanOrEqualTo(0.0d)))
		//.body("rating.rate", everyItem(lessThanOrEqualTo(5.0d)))
		//.body("[0].rating.rate",allOf(greaterThanOrEqualTo(0.0f),lessThanOrEqualTo(5.0f)))
		
		.body("id",hasSize(20));
		
		
		
		
	}

	
}

