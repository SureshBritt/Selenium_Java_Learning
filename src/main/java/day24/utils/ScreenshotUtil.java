package day24.utils;

import org.openqa.selenium.*;
import java.io.File;
import java.nio.file.Files;
public class ScreenshotUtil {
public static String capture(WebDriver driver, String name) {
        try {
            String path = "screenshots/" + name + "_" + System.currentTimeMillis() + ".png";
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), new File(path).toPath());
            return path;
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
            return null;
        }
    }
}
