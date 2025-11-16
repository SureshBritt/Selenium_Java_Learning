package day24.utils;

import java.io.FileInputStream;
import java.util.Properties;
public class ConfigReader {
public static Properties prop;
public static void loadConfig() {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream("config.properties");
            prop.load(fis);
        } catch (Exception e) {
            System.out.println("Unable to load config file: " + e.getMessage());
        }
    }
public static String get(String key) {
        return prop.getProperty(key);
    }
}
