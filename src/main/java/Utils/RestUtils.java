package Utils;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

import static javax.swing.text.DefaultStyledDocument.ElementSpec.ContentType;

public class RestUtils {

 public static Response PerformPost(String endpoint, String requestpayload , Map<String,String> headers) {

     return RestAssured.given().log().all()
             .baseUri(endpoint)
             .headers(headers)

             .body(requestpayload)
             .post();


 }


}
