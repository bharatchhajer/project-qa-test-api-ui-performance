package com.js.api_tests.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

import org.testng.annotations.Test;

import com.js.api_tests.specs.ApiSpecs;

import io.restassured.specification.RequestSpecification;

public class LoginTest {
	String loginBody = """
			{
			 	"email": "bharatchhajer.work@gmail.com",
			 	"password": "bharatchhajer"
			}
			""";
	String patchFirstName = """
			{
			    "firstName": "Updated firstName"
			}
			""";
	String token;
	
	@Test
	public void test_valid_login() {
		RequestSpecification rs = ApiSpecs.basicRequestSpec();
		
		token = given().spec( rs ).body(loginBody)
						.when().post("/users/login")
						.then().statusCode(200)
							.body("token", notNullValue() )
							.extract().path( "token" );
				
		
	}
	
	@Test
	public void test_update_username() {
		test_valid_login();
		RequestSpecification rs = ApiSpecs.basicRequestSpec();
		
		given().spec( rs ).body(patchFirstName)
				.header("Authorization", "Bearer " + token)
			.when().patch("users/me")
			.then().statusCode(200)
				.body("firstName", equalTo("Updated firstName"));
		
		
	}

}
