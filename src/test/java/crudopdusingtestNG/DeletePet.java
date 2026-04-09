package crudopdusingtestNG;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class DeletePet {
	@Test
     public void DeletePet() {
    	 RestAssured.given()
    	 
    	 .when()
    	 .delete("https://petstore.swagger.io/v2/pet/3\r\n"
    	 		)
    	 
    	 .then()
    	 .statusCode(404)
    	 .log().all();
     }
}
