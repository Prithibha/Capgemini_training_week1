package fakerestapi;

import io.restassured.RestAssured;

public class DeleteAAuthor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
RestAssured.given()
        
        .when()
            .delete("https://fakerestapi.azurewebsites.net/api/v1/Authors/598\r\n"
            	)
         
        .then()
             .log().all();
	}

}
