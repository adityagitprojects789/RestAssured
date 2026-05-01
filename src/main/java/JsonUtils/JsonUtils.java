package JsonUtils;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class JsonUtils {

 /*   public static Map<String, Object> readJson (String uri)
    {
        Map<String,Object> endpoint = new HashMap<>();
        endpoint.put("uri",uri);

        return endpoint;
    } */
 private static ObjectMapper objectMapper = new ObjectMapper();
/*    public static Map<String, String> getJsonDataAsMap(String jsonFileName)
    {
            String completeJsonFilePath = System.getProperty("user.dir")+ "/src/test/resources/" + jsonFileName;
           Map<String,String> data = objectMapper.readValue(new File(completeJsonFilePath), new TypeReference<>() {});
            return data;
    }*/
}
