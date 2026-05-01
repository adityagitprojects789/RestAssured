package Utils;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;
import java.util.Objects;

import static io.restassured.RestAssured.given;
import static javax.swing.text.DefaultStyledDocument.ElementSpec.ContentType;

public class RestUtils {

 public static Response PerformPost(String endpoint, String requestpayload , Map<String,String> headers) {

     return RestAssured.given().log().all()
             .baseUri(endpoint)
             .headers(headers)
             .body(requestpayload)
             .post()
             .then().log().all().extract().response();
 }

    public static Response PerformPost(String endpoint, Map<String, Object> requestpayload , Map<String,String> headers) {

        return RestAssured.given().log().all()
                .baseUri(endpoint)
                .headers(headers)
                .body(requestpayload)
                .post()
                .then().log().all().extract().response();
    }

    public static Response PerformGet(String endpoint, Map<String,String> headers) {
    return RestAssured.given().log().all()
             .baseUri(endpoint)
            .headers(headers)
             .get()
            .then().log().all().extract().response();
    }
}
