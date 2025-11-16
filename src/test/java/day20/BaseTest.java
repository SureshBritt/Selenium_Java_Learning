package day20;

//===== File: BaseTest.java =====

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BaseTest {
 protected WebDriver driver;

 @BeforeClass
 public void setUp() {
     ChromeOptions options = new ChromeOptions();
     // Enable browser console logs
     Map<String, Object> logPrefs = new HashMap<>();
     logPrefs.put("browser", "ALL");
     options.setCapability("goog:loggingPrefs", logPrefs);

     WebDriverManager.chromedriver().setup();
     driver = new ChromeDriver(options);
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     driver.manage().window().maximize();
 }

 @AfterClass(alwaysRun = true)
 public void tearDown() {
     if (driver != null) driver.quit();
 }

 // ---------- Artifacts helpers ----------
 protected static String ts() {
     return new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
 }

 /** Creates a timestamped folder per test under ./artifacts/ */
 protected Path ensureTestFolder(String methodName) {
     String folder = "artifacts/" + methodName + "_" + ts();
     try {
         return Files.createDirectories(Path.of(folder));
     } catch (Exception e) {
         throw new RuntimeException(e);
     }
 }

 /** Viewport or full-page screenshot (full page when driver supports HasFullPageScreenshot). */
 protected File takeScreenshot(String filePathNoExt) {
     try {
       
         File out = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
         File dest = new File(filePathNoExt + ".png");
         Files.createDirectories(dest.getParentFile().toPath());
         Files.copy(out.toPath(), dest.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
         return dest;
     } catch (Exception e) {
         throw new RuntimeException("Screenshot failed: " + e.getMessage(), e);
     }
 }

 /** Element-only screenshot (Selenium 4). */
 protected File takeElementScreenshot(WebElement el, String filePathNoExt) {
     try {
         File src = el.getScreenshotAs(OutputType.FILE);
         File dest = new File(filePathNoExt + ".png");
         Files.createDirectories(dest.getParentFile().toPath());
         Files.copy(src.toPath(), dest.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
         return dest;
     } catch (Exception e) {
         throw new RuntimeException("Element screenshot failed: " + e.getMessage(), e);
     }
 }

 /** Saves ONLY SEVERE browser console logs to file and returns the file. */
 protected File saveSevereConsoleLogs(String filePathNoExt) {
     try {
         LogEntries entries = driver.manage().logs().get(LogType.BROWSER);
         File dest = new File(filePathNoExt + ".log");
         Files.createDirectories(dest.getParentFile().toPath());
         try (FileWriter fw = new FileWriter(dest)) {
             for (LogEntry le : entries) {
                 if (le.getLevel().intValue() >= Level.SEVERE.intValue()) {
                     fw.write("[" + le.getLevel() + "] " + new Date(le.getTimestamp()) + " - " + le.getMessage() + System.lineSeparator());
                 }
             }
         }
         return dest;
     } catch (Exception e) {
         throw new RuntimeException("Saving console logs failed: " + e.getMessage(), e);
     }
 }

 public WebDriver getDriver() { return driver; }
}

