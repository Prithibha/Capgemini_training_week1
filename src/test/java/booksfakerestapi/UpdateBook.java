package booksfakerestapi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateBook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		.contentType(ContentType.JSON)
		
		.body("{\r\n"
				+ "  \"id\": 187,\r\n"
				+ "  \"title\": \"life1\",\r\n"
				+ "  \"description\": \"string\",\r\n"
				+ "  \"pageCount\": 0,\r\n"
				+ "  \"excerpt\": \"string\",\r\n"
				+ "  \"publishDate\": \"2026-03-07T06:28:39.078Z\"\r\n"
				+ "}")
		.when()
		.put("https://fakerestapi.azurewebsites.net/api/v1/Books/187\r\n"
		
)
		
		.then()
		.statusCode(200)
		.log().all();
	}

}
