package ninza_hrm;

import io.restassured.RestAssured;

public class DeleteAProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        RestAssured.given()
        
        .when()
            .delete("http://49.249.28.218:8091/project/NH_PROJ_2919\r\n")
         
        .then()
             .log().all();
	}

}
