package ninza_hrm;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class Create {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        RestAssured.given()
        .contentType(ContentType.XML)
        
        .body("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
        		+ "<Project>\r\n"
        		+ "	<createdBy>Prithibha</createdBy>\r\n"
        		+ "	<projectName>AirPollutionController</projectName>\r\n"
        		+ "	<status>Completed</status>\r\n"
        		+ "	<teamSize>0</teamSize>\r\n"
        		+ "</Project>")
        
        .when()
            .post("http://49.249.28.218:8091/addProject\r\n")
           
        .then()
        .statusCode(201)
        .log().all();
	}

}
