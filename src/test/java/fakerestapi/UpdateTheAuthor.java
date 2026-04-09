package fakerestapi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateTheAuthor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		.contentType(ContentType.JSON)
		
		.body("{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"idBook\": 58,\r\n"
				+ "  \"firstName\": \"string\",\r\n"
				+ "  \"lastName\": \"string\"\r\n"
				+ "}")
		.when()
		.put("https://fakerestapi.azurewebsites.net/api/v1/Authors/597"
)
		
		.then()
		.statusCode(200)
		.log().all();
	}

}
