package crudoperation_petstore;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdatePetID {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		.contentType(ContentType.JSON)
		
		.body("{\r\n"
				+ "  \"id\": 9223372036854775807,\r\n"
				+ "  \"category\": {\r\n"
				+ "    \"id\": 0,\r\n"
				+ "    \"name\": \"string\"\r\n"
				+ "  },\r\n"
				+ "  \"name\": \"doggie\",\r\n"
				+ "  \"photoUrls\": [\r\n"
				+ "    \"string\"\r\n"
				+ "  ],\r\n"
				+ "  \"tags\": [\r\n"
				+ "    {\r\n"
				+ "      \"id\": 0,\r\n"
				+ "      \"name\": \"string\"\r\n"
				+ "    }\r\n"
				+ "  ],\r\n"
				+ "  \"status\": \"available\"\r\n"
				+ "}")
		.when()
		.put("https://petstore.swagger.io/v2/pet\r\n")
		
		.then()
		.statusCode(200)
		.log().all();
	}
}
