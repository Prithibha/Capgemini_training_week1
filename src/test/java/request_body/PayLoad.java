package request_body;

public class PayLoad {
     public static String CreateAProject() {
    	  return"{\r\n"
    	  		+ "  \"createdBy\": \"Prithi\",\r\n"
    	  		+ "  \"projectName\": \"System\",\r\n"
    	  		+ "  \"status\": \"Created\",\r\n"
    	  		+ "  \"teamSize\": 0\r\n"
    	  		+ "}";
    
     }
}
