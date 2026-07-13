package com.js.api_tests.specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class ApiSpecs {
	
	public static RequestSpecification basicRequestSpec() {
		return new RequestSpecBuilder()
				.setBaseUri("https://thinking-tester-contact-list.herokuapp.com")
				.setAccept(ContentType.JSON)
				.setContentType( ContentType.JSON )
				.addHeader("X-Source", "ProjectAllTests")
				.addFilter( new RequestLoggingFilter() )
				.addFilter( new ResponseLoggingFilter() )
				.build();
	}

}
