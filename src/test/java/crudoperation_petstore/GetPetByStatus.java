package crudoperation_petstore;

import io.restassured.RestAssured;

public class GetPetByStatus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        RestAssured.given()
        
        
        //HTTP Method
        .when()
            .get("https://petstore.swagger.io/v2/pet/findByStatus?status=pending")
            
        //REsponse
            .then()
               .statusCode(200)
               .log().all();
	}

}
