package crudopdusingtestNG;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class GetPetById {
	@Test
	
     public void GePetByID() {
    	 RestAssured.given()
    	 
    	 .when()
    	    .get("https://petstore.swagger.io/v2/pet/2")
    	    
    	   .then().statusCode(200)
    	   .log().all();
     }
}
