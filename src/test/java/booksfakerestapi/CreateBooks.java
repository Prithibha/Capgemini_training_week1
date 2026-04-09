package booksfakerestapi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateBooks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
        .contentType(ContentType.JSON)
        
        .body("{\r\n"
        		+ "  \"id\": 2,\r\n"
        		+ "  \"title\": \"Life\",\r\n"
        		+ "  \"description\": \"string\",\r\n"
        		+ "  \"pageCount\": 0,\r\n"
        		+ "  \"excerpt\": \"string\",\r\n"
        		+ "  \"publishDate\": \"2026-03-07T06:21:26.578Z\"\r\n"
        		+ "}")
        
        .when()
            .post("https://fakerestapi.azurewebsites.net/api/v1/Books")
           
        .then()
        .statusCode(200)
        .log().all();
	}

}
