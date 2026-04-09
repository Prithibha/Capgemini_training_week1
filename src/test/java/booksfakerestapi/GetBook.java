package booksfakerestapi;

import io.restassured.RestAssured;

public class GetBook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        RestAssured.given()
        
        .when()
            .get("https://fakerestapi.azurewebsites.net/api/v1/Books")
            
        .then()
            .log().all();
	}

}
