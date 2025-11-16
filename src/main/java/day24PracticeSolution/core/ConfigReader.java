package day24PracticeSolution.core;



import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.nio.file.Paths;

public class ConfigReader {
    private static final Properties P = new Properties();
    static {
        try (FileInputStream fis = new FileInputStream(
                Paths.get("src","test","resources","config.properties").toString())) {
            P.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load config.properties", e);
        }
    }
    public static String get(String key) { return System.getProperty(key, P.getProperty(key)); }
}
