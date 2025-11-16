package day24PracticeSolution.core;



import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {
    public static String capturePage(WebDriver driver, String baseFolder) {
        try {
            String ts = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
            String dir = baseFolder + "_" + ts;
            Files.createDirectories(Paths.get(dir));
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = Paths.get(dir, "page.png").toFile();
            FileUtils.copyFile(src, dest);
            return dest.getAbsolutePath();
        } catch (Exception e) {
            return null;
        }
    }
}
