package com.inkarto.utilities;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import java.io.FileWriter;
import java.io.IOException;

public class JsonWriterUtil {

    /**
     * Writes any JSON object to a specified file.
     */
    public static void writeJsonToFile(String filePath, JSONObject data) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(data.toJSONString());
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to write JSON file: " + e.getMessage(), e);
        }
    }

    /**
     * Writes a list of strings under a key ("results") to a JSON file.
     */
    public static void writeListToJsonFile(String filePath, java.util.List<String> list) {
        JSONObject json = new JSONObject();
        JSONArray array = new JSONArray();
        array.addAll(list);
        json.put("results", array);

        writeJsonToFile(filePath, json);
    }
}
