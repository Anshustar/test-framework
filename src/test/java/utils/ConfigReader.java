package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {


    private static Properties properties;
    private static final String filePath = "src/test/resources/config.properties";
    public static void loadProperties() {
        properties = new Properties();

        try {
            FileInputStream fis = new FileInputStream(filePath);
            properties.load(fis);
        }
        catch (IOException e) {
            throw new RuntimeException("Unable to load property file: " + filePath);
        }
    }

    public static String get(String key) {
        loadProperties();
        return properties.getProperty(key);
    }


}
