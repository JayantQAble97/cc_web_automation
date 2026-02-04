
package com.cc.automation.utils;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileReader;
import java.io.IOException;

public class JsonDataReader {
    public static JsonObject readJson(String page, String key) throws IOException {
        FileReader reader = new FileReader("src/test/resources/testdata/pages/" + page + "Data.json");
        JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();
        return jsonObject.getAsJsonObject(key);
    }
}
