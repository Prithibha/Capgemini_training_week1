package ninza_hrm;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateAProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		.contentType(ContentType.JSON)
		
		.body("{\r\n"
				+ "  \"createdBy\": \"Nithya\",\r\n"
				+ "  \"projectName\": \"System\",\r\n"
				+ "  \"status\": \"Ongoig\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}")
		.when()
		.put("http://49.249.28.218:8091/project/NH_PROJ_2361"
)
		
		.then()
		.statusCode(200)
		.log().all();
	}

}
