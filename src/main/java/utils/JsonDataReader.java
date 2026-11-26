package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class JsonDataReader {
    private static final JsonNode rootNode;

    static {
        try (InputStream is = JsonDataReader.class.getClassLoader().getResourceAsStream("testdata.json")) {
            if (is == null) {
                throw new RuntimeException("testdata.json not found in classpath");
            }
            ObjectMapper mapper = new ObjectMapper();
            rootNode = mapper.readTree(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read testdata.json", e);
        }
    }

    public static JsonNode getSection(String sectionName) {
        return rootNode.get(sectionName);
    }
}
