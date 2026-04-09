package fakerestapi;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
public class CreateAuthors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
        .contentType(ContentType.JSON)
        
        .body("{\r\n"
        		+ "  \"id\": 31,\r\n"
        		+ "  \"idBook\": 0,\r\n"
        		+ "  \"firstName\": \"string\",\r\n"
        		+ "  \"lastName\": \"string\"\r\n"
        		+ "}")
        
        .when()
            .post("https://fakerestapi.azurewebsites.net/api/v1/Authors")
           
        .then()
        .statusCode(200)
        .log().all();
	}

}
