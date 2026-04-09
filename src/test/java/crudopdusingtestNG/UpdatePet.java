package crudopdusingtestNG;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import org.testng.annotations.Test;
public class UpdatePet {
	@Test
     public void UpdatePet() {
    	 RestAssured.given()

    	 .contentType(ContentType.JSON)
    	 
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
    	 
    	 .when().put("https://petstore.swagger.io/v2/pet\r\n"
    	 		)
    	 
    	 .then()
    	 .statusCode(200)
    	 .log().all();
    	 
    
     }
}
