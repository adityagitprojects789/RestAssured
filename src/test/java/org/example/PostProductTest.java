package org.example;

import Utils.RestUtils;
import io.restassured.response.Response;
import junit.framework.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class PostProductTest {

    @Test
    public  void createProduct() {
                String endpoint = "https://fakestoreapi.com/products";
                Map<String,Object> payload = Payloads.getProductPayloadFromMap("181","string","0.1","string","string","http://example.com");
        Response response = RestUtils.PerformPost(endpoint,payload,new HashMap<>());
        Assert.assertEquals(201, response.statusCode());
    }
}
