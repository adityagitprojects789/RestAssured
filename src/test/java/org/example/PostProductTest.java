package org.example;

import JsonUtils.JsonUtils;
import Utils.RestUtils;
import io.restassured.response.Response;
import junit.framework.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.example.Base.endpoint;

public class PostProductTest extends ProductAPIs {

    @Test
    public  void createProduct() throws IOException {
        //        Map<String,String> data = JsonUtils.getJsonDataAsMap("ProductEnvironments.dev/ProductApiData.json");
      //  String endpoint = data.get("createProductPostEndpoint");
                //      Map<String, Object> endpoint = JsonUtils.JsonUtils.readJson("https://fakestoreapi.com/products");
                Map<String,Object> payload = Payloads.getProductPayloadFromMap("181","string","0.1","string","string","http://example.com");
           //     Response response = RestUtils.PerformPost(endpoint,payload ,new HashMap<>());
        Response response = createProduct(payload);
                Assert.assertEquals(201, response.statusCode());
    }
}
