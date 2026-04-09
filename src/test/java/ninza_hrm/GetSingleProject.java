package ninza_hrm;

import io.restassured.RestAssured;

public class GetSingleProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        RestAssured.given()
        
        
        //HTTP Method
        .when()
            .get("http://49.249.28.218:8091/project/NH_PROJ_2361"
)
            
        //REsponse
            .then()
               .statusCode(200)
               .log().all();
	}

}
