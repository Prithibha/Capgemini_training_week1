package crudoperation_petstore;

import io.restassured.RestAssured;

public class DeletePet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        RestAssured.given()
        
        .when()
            .delete("https://petstore.swagger.io/v2/pet/9223372036854775807\r\n"
            	)
         
        .then()
             .log().all();
	}

}
