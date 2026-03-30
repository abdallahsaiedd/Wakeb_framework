package utilities;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class JsonDataReader {

    private static ObjectMapper mapper = new ObjectMapper();

    public static JsonNode readJsonFile(String fileName){
        try {
            InputStream input = JsonDataReader.class
                    .getClassLoader()
                    .getResourceAsStream("testdata/" + fileName);
            return mapper.readTree(input);
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public static String getValue(String fileName, String parent, String child){
        JsonNode jsonData = readJsonFile(fileName);
        return jsonData.get(parent).get(child).asText();
    }
}