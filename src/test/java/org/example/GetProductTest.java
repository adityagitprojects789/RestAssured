package org.example;

import Utils.RestUtils;
import io.restassured.response.Response;
import junit.framework.Assert;
import org.testng.annotations.Test;

import java.util.*;

public class GetProductTest {

    @Test
    public void GetProduct() {
        String endpoint = "https://fakestoreapi.com/products";

        Response response = RestUtils.PerformGet(endpoint, new HashMap<>());
        Assert.assertEquals(200, response.statusCode());
    }
}
