package day16;

//package your.package.name;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.nio.file.*;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FileUploadDownloadPractice {

 private static WebDriver driver;
 private static String downloadDir;

 public static void main(String[] args) throws Exception {

     System.out.println("=== File Upload & Download Practice ===\n");

     // 4️⃣ (Bonus) – Configure Chrome to auto-download files without prompt
     downloadDir = System.getProperty("user.dir") + "/downloads";
     Files.createDirectories(Path.of(downloadDir));

     ChromeOptions options = new ChromeOptions();
     Map<String, Object> prefs = new HashMap<>();
     prefs.put("download.default_directory", downloadDir);
     prefs.put("download.prompt_for_download", false);
     prefs.put("safebrowsing.enabled", true);
     options.setExperimentalOption("prefs", prefs);

     WebDriverManager.chromedriver().setup();
     driver = new ChromeDriver(options);
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

     try {
         exercise1_uploadWithSendKeys();
         exercise2_uploadWithRobot();
         exercise3_hiddenFileInputWithJS();
         exercise4_5_downloadAndVerify();
     } finally {
         Thread.sleep(2000);
         driver.quit();
         System.out.println("\n✅ Practice completed. Browser closed.");
     }
 }

 // 1️⃣ Upload file using sendKeys() on Herokuapp page
 private static void exercise1_uploadWithSendKeys() throws IOException, InterruptedException {
     System.out.println("1️⃣ Upload file using sendKeys() on Herokuapp page");

     driver.get("https://the-internet.herokuapp.com/upload");

     // Create a sample file to upload (or point to an existing one)
     String filePath = System.getProperty("user.dir") + "/upload-sendkeys.txt";
     Path file = Path.of(filePath);
     if (Files.notExists(file)) {
         Files.writeString(file, "Sample file for sendKeys upload test.");
     }

     WebElement fileInput = driver.findElement(By.id("file-upload"));
     fileInput.sendKeys(filePath);   // key point: no OS dialog needed

     driver.findElement(By.id("file-submit")).click();

     String uploadedName = driver.findElement(By.id("uploaded-files")).getText();
     System.out.println("Uploaded file name shown on page: " + uploadedName);

     Thread.sleep(2000);
     System.out.println("--------------------------------------------------\n");
 }

 // 2️⃣ Upload file using Robot class on a site with OS popup
 private static void exercise2_uploadWithRobot() throws Exception {
     System.out.println("2️⃣ Upload file using Robot class (native file chooser)");

     driver.get("https://the-internet.herokuapp.com/upload");
     Thread.sleep(1000);

     // Click on the file input – on many sites this opens the OS file chooser
     WebElement fileInputButton = driver.findElement(By.id("file-upload"));
     fileInputButton.click();

     // Prepare file path
     String filePath = System.getProperty("user.dir") + "/upload-robot.txt";
     Path file = Path.of(filePath);
     if (Files.notExists(file)) {
         Files.writeString(file, "Sample file for Robot upload test.");
     }

     // Use Robot to handle the native dialog
     uploadFileWithRobot(filePath);

     // Submit
     driver.findElement(By.id("file-submit")).click();
     String uploadedName = driver.findElement(By.id("uploaded-files")).getText();
     System.out.println("Uploaded via Robot, file name shown: " + uploadedName);

     Thread.sleep(2000);
     System.out.println("--------------------------------------------------\n");
 }

 // Helper: Robot to operate OS-level file chooser
 private static void uploadFileWithRobot(String filePath) throws Exception {
     Robot robot = new Robot();
     robot.setAutoDelay(500);

     // Copy path to clipboard
     StringSelection selection = new StringSelection(filePath);
     Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

     // CTRL + V
     robot.keyPress(KeyEvent.VK_CONTROL);
     robot.keyPress(KeyEvent.VK_V);
     robot.keyRelease(KeyEvent.VK_V);
     robot.keyRelease(KeyEvent.VK_CONTROL);

     // ENTER
     robot.keyPress(KeyEvent.VK_ENTER);
     robot.keyRelease(KeyEvent.VK_ENTER);
 }

 // 3️⃣ Handle hidden file input using JavaScriptExecutor
 private static void exercise3_hiddenFileInputWithJS() throws IOException, InterruptedException {
     System.out.println("3️⃣ Handle hidden file input using JavaScriptExecutor");

     driver.get("https://the-internet.herokuapp.com/upload");
     Thread.sleep(1000);

     WebElement fileInput = driver.findElement(By.id("file-upload"));

     // Simulate "hidden" input by hiding it with JS (for demo),
     // then "unhide" it using JS before sendKeys().
     JavascriptExecutor js = (JavascriptExecutor) driver;

     js.executeScript("arguments[0].style.display='none';", fileInput);
     System.out.println("File input is now hidden (display:none).");

     // Now use JS to make it visible again & interact
     js.executeScript("arguments[0].style.display='block'; arguments[0].style.visibility='visible';", fileInput);

     String filePath = System.getProperty("user.dir") + "/upload-hidden-js.txt";
     Path file = Path.of(filePath);
     if (Files.notExists(file)) {
         Files.writeString(file, "Sample file for hidden input via JS.");
     }

     fileInput.sendKeys(filePath);
     driver.findElement(By.id("file-submit")).click();
     String uploadedName = driver.findElement(By.id("uploaded-files")).getText();
     System.out.println("Uploaded using JS-handled hidden input, file name: " + uploadedName);

     Thread.sleep(2000);
     System.out.println("--------------------------------------------------\n");
 }

 // 4️⃣ + 5️⃣ – Download file & verify it exists and print size
 private static void exercise4_5_downloadAndVerify() throws InterruptedException, IOException {
     System.out.println("4️⃣ Bonus 🎯 – Chrome auto-download configured to:");
     System.out.println("   " + downloadDir);
     System.out.println("5️⃣ Pro – Download file and verify it exists, then print size");

     driver.get("https://the-internet.herokuapp.com/download");
     Thread.sleep(1000);

     // Click the first available file link
     List<WebElement> links = driver.findElements(By.cssSelector(".example a"));
     if (links.isEmpty()) {
         System.out.println("⚠️ No downloadable files found on the page.");
         return;
     }

     String fileName = links.get(0).getText().trim();
     System.out.println("Downloading file: " + fileName);
     links.get(0).click();

     // Wait a bit for download (for demo; in real tests, poll until exists)
     Thread.sleep(5000);

     Path downloadedFile = Paths.get(downloadDir, fileName);
     if (Files.exists(downloadedFile)) {
         long sizeBytes = Files.size(downloadedFile);
         double sizeKB = sizeBytes / 1024.0;

         System.out.println("✅ File downloaded successfully: " + downloadedFile.toAbsolutePath());
         System.out.printf("   Size: %d bytes (%.2f KB)%n", sizeBytes, sizeKB);
     } else {
         System.out.println("❌ File not found in download directory: " + downloadedFile.toAbsolutePath());
     }

     System.out.println("--------------------------------------------------\n");
 }
}
