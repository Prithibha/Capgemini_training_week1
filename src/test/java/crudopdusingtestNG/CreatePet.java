package crudopdusingtestNG;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import org.testng.annotations.Test;
@Test
public class CreatePet {
     
     public CreatePet() {
    	 RestAssured.given()
    	 .contentType(ContentType.JSON)
    	 .body("{\r\n"
    	 		+ "  \"id\": 3,\r\n"
    	 		+ "  \"category\": {\r\n"
    	 		+ "    \"id\": 0,\r\n"
    	 		+ "    \"name\": \"string\"\r\n"
    	 		+ "  },\r\n"
    	 		+ "  \"name\": \"scooby\",\r\n"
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
