package org.example;

import Utils.RestUtils;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class ProductAPIs {

    public Response createProduct(Map<String, Object> createProductPayload) {
        String endpoint = Base.endpoint;
        return RestUtils.PerformPost(endpoint,createProductPayload , new HashMap<>());
    }
}
