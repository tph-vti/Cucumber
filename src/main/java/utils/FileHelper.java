package utils;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class FileHelper {

    private static final String TEST_DATA_PATH =
            "src/main/resources/";

    private static JSONObject readJson(String fileName) {
        try {
            File file = new File(TEST_DATA_PATH + fileName);
            String content = new String(Files.readAllBytes(file.toPath()));
            return new JSONObject(content);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Cannot read json file: " + fileName, e
            );
        }
    }

    // Example path: "validForm.firstName"
    public static String getString(String fileName, String path) {
        JSONObject json = readJson(fileName);
        String[] keys = path.split("\\.");

        Object value = json;
        for (String key : keys) {
            value = ((JSONObject) value).get(key);
        }
        return value.toString();
    }

    // Example path: "validForm.hobbies"
    public static List<String> getList(String fileName, String path) {
        JSONObject json = readJson(fileName);
        String[] keys = path.split("\\.");

        Object value = json;
        for (String key : keys) {
            value = ((JSONObject) value).get(key);
        }

        JSONArray array = (JSONArray) value;
        List<String> result = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            result.add(array.getString(i));
        }
        return result;
    }
}
