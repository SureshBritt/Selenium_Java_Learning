package day13;

//package your.package.name;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdvancedKeyboardAndFileActions {

 private static WebDriver driver;
 private static Actions actions;
 private static String downloadDir;

 public static void main(String[] args) throws Exception {

     System.out.println("=== Advanced Keyboard & File Upload/Download Practice ===\n");

     // ----- Exercise 5: set ChromeOptions with default download directory -----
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

     actions = new Actions(driver);

     try {
         exercise1_typeUppercaseAndEnter();
         exercise2_fileUploadSendKeys();
         exercise3_fileUploadWithRobot();
         exercise4_ctrlACVShortcuts();
         exercise5_fileDownloadDemo();
     } finally {
         Thread.sleep(2000);
         driver.quit();
         System.out.println("\n✅ Practice completed. Browser closed.");
     }
 }

 // 1️⃣ Use Actions to type text in UPPERCASE and press Enter
 private static void exercise1_typeUppercaseAndEnter() throws InterruptedException {
     System.out.println("1️⃣ Type uppercase text with Actions + press Enter");

     driver.get("https://www.google.com/");
     Thread.sleep(1000);

     WebElement searchBox = driver.findElement(By.name("q"));

     // Click in the box
     searchBox.click();

     // Hold SHIFT while typing → uppercase, then press ENTER
     actions
             .keyDown(Keys.SHIFT)
             .sendKeys("selenium automation")
             .keyUp(Keys.SHIFT)
             .sendKeys(Keys.ENTER)
             .perform();

     System.out.println("Typed 'SELENIUM AUTOMATION' and pressed Enter.");
     Thread.sleep(2000);
 }

 // 2️⃣ Automate file upload via sendKeys() on Herokuapp upload page
 private static void exercise2_fileUploadSendKeys() throws Exception {
     System.out.println("\n2️⃣ File upload via sendKeys() on Herokuapp");

     driver.get("https://the-internet.herokuapp.com/upload");

     // 👉 Change this to an actual file path on your machine
     String filePath = System.getProperty("user.dir") + "/sample-upload.txt";

     // Create a dummy file if it doesn't exist
     Path file = Path.of(filePath);
     if (Files.notExists(file)) {
         Files.writeString(file, "Sample file for upload test.");
     }

     WebElement uploadInput = driver.findElement(By.id("file-upload"));
     uploadInput.sendKeys(filePath);  // no OS dialog needed

     driver.findElement(By.id("file-submit")).click();

     String uploadedText = driver.findElement(By.id("uploaded-files")).getText();
     System.out.println("Uploaded file name displayed: " + uploadedText);
     Thread.sleep(2000);
 }

 // 3️⃣ Automate file upload using Robot on a site with native file picker
 private static void exercise3_fileUploadWithRobot() throws Exception {
     System.out.println("\n3️⃣ File upload using Robot (native dialog simulation)");

     driver.get("https://the-internet.herokuapp.com/upload");
     Thread.sleep(1000);

     // 👉 In reality, sendKeys() is preferred for web inputs,
     // but this demonstrates Robot usage for native dialogs.

     WebElement chooseFileButton = driver.findElement(By.id("file-upload"));
     chooseFileButton.click(); // This would normally open native file chooser

     String filePath = System.getProperty("user.dir") + "/robot-upload.txt";
     Path file = Path.of(filePath);
     if (Files.notExists(file)) {
         Files.writeString(file, "Robot upload sample.");
     }

     uploadWithRobot(filePath);

     // After Robot selects file + presses Enter, click upload
     driver.findElement(By.id("file-submit")).click();
     String uploadedText = driver.findElement(By.id("uploaded-files")).getText();
     System.out.println("Uploaded via Robot, file name displayed: " + uploadedText);
     Thread.sleep(2000);
 }

 // Helper: use Robot to interact with native file dialog
 private static void uploadWithRobot(String filePath) throws Exception {
     Robot robot = new Robot();
     robot.setAutoDelay(500);

     // Copy file path to clipboard
     StringSelection ss = new StringSelection(filePath);
     Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);

     // CTRL + V (paste)
     robot.keyPress(KeyEvent.VK_CONTROL);
     robot.keyPress(KeyEvent.VK_V);
     robot.keyRelease(KeyEvent.VK_V);
     robot.keyRelease(KeyEvent.VK_CONTROL);

     // ENTER
     robot.keyPress(KeyEvent.VK_ENTER);
     robot.keyRelease(KeyEvent.VK_ENTER);
 }

 // 4️⃣ Bonus – simulate Ctrl + A, Ctrl + C, Ctrl + V in a textbox
 private static void exercise4_ctrlACVShortcuts() throws InterruptedException {
     System.out.println("\n4️⃣ Bonus 🎯 – Ctrl + A, Ctrl + C, Ctrl + V in a textbox");

     driver.get("https://the-internet.herokuapp.com/login");

     WebElement username = driver.findElement(By.id("username"));
     WebElement password = driver.findElement(By.id("password"));

     // Type initial text in username
     username.click();
     username.sendKeys("Keyboard Shortcuts Demo");

     // Ctrl + A (select all text)
     actions
             .keyDown(Keys.CONTROL)
             .sendKeys("a")
             .keyUp(Keys.CONTROL)
             .perform();

     // Ctrl + C (copy)
     actions
             .keyDown(Keys.CONTROL)
             .sendKeys("c")
             .keyUp(Keys.CONTROL)
             .perform();

     // Move to password field
     password.click();

     // Ctrl + V (paste)
     actions
             .keyDown(Keys.CONTROL)
             .sendKeys("v")
             .keyUp(Keys.CONTROL)
             .perform();

     System.out.println("Copied text from username to password using Ctrl+A/C/V.");
     Thread.sleep(2000);
 }

 // 5️⃣ Pro – File download using ChromeOptions default directory
 private static void exercise5_fileDownloadDemo() throws InterruptedException {
     System.out.println("\n5️⃣ Pro – File download with custom Chrome download directory");
     System.out.println("Download directory set to: " + downloadDir);

     driver.get("https://the-internet.herokuapp.com/download");

     // Click the first available file link
     List<WebElement> files = driver.findElements(By.cssSelector(".example a"));
     if (!files.isEmpty()) {
         String fileName = files.get(0).getText();
         System.out.println("Clicking to download: " + fileName);
         files.get(0).click();
     } else {
         System.out.println("No files found to download on the page.");
     }

     // Wait a bit for download to complete (for demo purposes)
     Thread.sleep(4000);
     System.out.println("👉 Check the folder: " + downloadDir + " for the downloaded file.");
 }
}

