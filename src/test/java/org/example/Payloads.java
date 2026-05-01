package org.example;

import java.util.HashMap;
import java.util.Map;

public class Payloads {

    public static String getProductPayloadFromString(int id,String title,String price , String description, String category, String image)
    {
         String payload = "{\n" +
                 "\"id\": "+id+",\n" +
                 "\"title\": \""+title+"\",\n" +
                 "\"price\": "+price+",\n" +
                 "\"description\": \""+description+"\",\n" +
                 "\"category\": \""+category+"\",\n" +
                 "\"image\": \""+image+"\"\n" +
                 "}";
         return payload;
    }

    public static Map<String, Object> getProductPayloadFromMap(String id,String title,String price , String description, String category, String image)
    {
        Map<String,Object> payload = new HashMap<>();
        payload.put("id",id);
        payload.put("title",title);
        payload.put("price",price);
        payload.put("description",description);
        payload.put("category",category);
        payload.put("image",image);
        return  payload;
    }

}
