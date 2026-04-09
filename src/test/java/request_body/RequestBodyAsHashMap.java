package request_body;
import java.util.HashMap;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class RequestBodyAsHashMap {

	public static void main(String[] args) {
		HashMap<Object,Object> json_body=new HashMap<Object,Object>();
		json_body.put("createdBy","Prithi");
		json_body.put("projectName","System");
		json_body.put("status","Completed");
		json_body.put("teamSize",0);
		
        RestAssured.given()
              .contentType(ContentType.JSON)
              .body(json_body)
              .log().all()
              
              
        .when()
             .post("http://49.249.28.218:8091/addProject")
        
        
        
        .then()
            .log().all();
	}

}
