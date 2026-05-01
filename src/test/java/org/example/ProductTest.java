package org.example;

import Utils.RestUtils;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;

public class ProductTest {

    @Test
    public  void createProduct() {
                String endpoint = "https://fakestoreapi.com/products";
                String requestpayload = "{\n" +
                        "  \"id\": 127,\n" +
                        "  \"title\": \"string\",\n" +
                        "  \"price\": 0.1,\n" +
                        "  \"description\": \"string\",\n" +
                        " \"category\": \"string\",\n" +
                        "  \"image\": \"http://example.com\"\n" +
                        "}";
        Response response = RestUtils.PerformPost(endpoint,requestpayload,new HashMap<>());
        Assert.assertEquals(201, response.statusCode());
    }
}
