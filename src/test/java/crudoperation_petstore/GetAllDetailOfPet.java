package crudoperation_petstore;
import io.restassured.RestAssured;
public class GetAllDetailOfPet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Pre-condition
        RestAssured.given()
        
        
        //HTTP Method
        .when()
            .get("https://petstore.swagger.io/v2/pet/1")
            
        //REsponse
            .then()
               .statusCode(200)
               .log().all();
	}

}
