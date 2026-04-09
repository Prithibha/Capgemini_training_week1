package fakerestapi;

import io.restassured.RestAssured;

public class GetAuthors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        RestAssured.given()
        
        .when()
            .get("https://fakerestapi.azurewebsites.net/api/v1/Authors\r\n")
            
        .then()
            .log().all();
	}

}
