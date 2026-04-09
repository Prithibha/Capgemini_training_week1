package crudoperation_petstore;

import io.restassured.RestAssured;

public class CreatePet {

	public static void main(String[] args) {
		RestAssured.given()
		
		.header("Content-Type", "application/json")
		.body("{\r\n"
				+ "  \"id\": 0,\r\n"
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
		.post("https://petstore.swagger.io/v2/pet")
		
		.then()
		.statusCode(200)
		.log().all();
	}

}
