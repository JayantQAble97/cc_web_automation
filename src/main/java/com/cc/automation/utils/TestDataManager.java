
package com.cc.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestDataManager {
    private static Properties envProperties;

    public static void loadEnvData(String env) throws IOException {
        envProperties = new Properties();

        String filePath;

        if (env != null && env.toLowerCase().startsWith("bobcard-")) {
            filePath = "src/test/resources/testdata/env/" + env + ".properties";
        } else {
            filePath = "src/test/resources/testdata/env/bobcard-" + env + ".properties";
        }

        try (FileInputStream fis = new FileInputStream(filePath)) {
            envProperties.load(fis);
        }
    }

    public static String getEnvData(String key) {
        return envProperties.getProperty(key);
    }
}
