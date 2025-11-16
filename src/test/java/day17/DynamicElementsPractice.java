package day17;

//package your.package.name;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class DynamicElementsPractice {

 private static WebDriver driver;
 private static WebDriverWait wait;

 public static void main(String[] args) throws InterruptedException {

     System.out.println("=== Dynamic Elements & Robust Waits Practice ===\n");

     WebDriverManager.chromedriver().setup();
     driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

     wait = new WebDriverWait(driver, Duration.ofSeconds(15));

     try {
         exercise1_helloWorldExplicitWait();
         exercise2_googleAjaxSuggestion();
         exercise3_dynamicXPathExamples();
         exercise4_waitForSpinnerAndVerify();
         exercise5_retryLogicForStale();
     } finally {
         Thread.sleep(2000);
         driver.quit();
         System.out.println("\n✅ Practice completed. Browser closed.");
     }
 }

 // 1️⃣ Handle “Hello World!” dynamic loading using explicit wait
 private static void exercise1_helloWorldExplicitWait() {
     System.out.println("1️⃣ Explicit wait for 'Hello World!' on dynamic loading");

     driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

     // Click Start
     driver.findElement(By.cssSelector("#start button")).click();

     // Explicit wait for the final text
     By helloLocator = By.cssSelector("#finish h4");
     WebElement hello = wait.until(
             ExpectedConditions.visibilityOfElementLocated(helloLocator)
     );

     System.out.println("Text appeared: " + hello.getText());
     System.out.println("--------------------------------------------------\n");
 }

 // 2️⃣ Handle Google AJAX suggestion list and click specific suggestion
 private static void exercise2_googleAjaxSuggestion() throws InterruptedException {
     System.out.println("2️⃣ Handle Google AJAX suggestion list and click suggestion");

     driver.get("https://www.google.com/");
     Thread.sleep(1000);

     // Accept cookies / consent if needed (best-effort)
     try {
         WebElement consent = driver.findElement(
                 By.xpath("//button//div[text()='I agree' or text()='Accept all']")
         );
         consent.click();
         Thread.sleep(1000);
     } catch (NoSuchElementException ignored) {}

     WebElement searchBox = driver.findElement(By.name("q"));
     searchBox.sendKeys("selenium");

     // Wait for suggestion list to appear
     List<WebElement> suggestions = wait.until(
             ExpectedConditions.visibilityOfAllElementsLocatedBy(
                     By.xpath("//ul[@role='listbox']//li")
             )
     );

     System.out.println("Suggestions shown:");
     for (WebElement sug : suggestions) {
         if (!sug.getText().isBlank()) {
             System.out.println(" - " + sug.getText());
         }
     }

     String targetText = "selenium webdriver";
     boolean clicked = false;
     for (WebElement sug : suggestions) {
         String text = sug.getText().toLowerCase();
         if (text.contains("selenium webdriver")) {
             System.out.println("Clicking suggestion: " + sug.getText());
             sug.click();
             clicked = true;
             break;
         }
     }

     // Fallback: click first non-empty suggestion
     if (!clicked) {
         for (WebElement sug : suggestions) {
             if (!sug.getText().isBlank()) {
                 System.out.println("Target not found, clicking first suggestion: " + sug.getText());
                 sug.click();
                 break;
             }
         }
     }

     Thread.sleep(2000);
     System.out.println("Result page title: " + driver.getTitle());
     System.out.println("--------------------------------------------------\n");
 }

 // 3️⃣ Write XPath for a dynamic element using starts-with() and contains()
 private static void exercise3_dynamicXPathExamples() {
     System.out.println("3️⃣ Dynamic XPath examples with starts-with() and contains()");

     String xp1 = "//input[starts-with(@id,'user')]";          // e.g. dynamic user id
     String xp2 = "//button[contains(@class,'submit')]";        // button with dynamic classes
     String xp3 = "//div[contains(text(),'Hello World')]";      // element whose text contains string
     String xp4 = "//a[starts-with(text(),'Click here')]";      // link with dynamic trailing text

     System.out.println("Example 1: " + xp1);
     System.out.println("Example 2: " + xp2);
     System.out.println("Example 3: " + xp3);
     System.out.println("Example 4: " + xp4);

     System.out.println("Use these patterns whenever id/class/text has dynamic parts.");
     System.out.println("--------------------------------------------------\n");
 }

 // 4️⃣ Bonus 🎯 – Wait for spinner to disappear and verify final text
 private static void exercise4_waitForSpinnerAndVerify() {
     System.out.println("4️⃣ Bonus 🎯 – Wait for spinner to disappear, then verify text");

     driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

     driver.findElement(By.cssSelector("#start button")).click();

     By spinner = By.id("loading");        // spinner/loading div
     By finishText = By.cssSelector("#finish h4");

     // Wait until spinner disappears
     wait.until(ExpectedConditions.invisibilityOfElementLocated(spinner));

     // Now wait for final text to be visible and verify
     WebElement hello = wait.until(
             ExpectedConditions.visibilityOfElementLocated(finishText)
     );
     String text = hello.getText();
     System.out.println("Final text after spinner: " + text);
     System.out.println("Text equals 'Hello World!'? " + "Hello World!".equals(text));
     System.out.println("--------------------------------------------------\n");
 }

 // 5️⃣ Pro – Implement retry logic for StaleElementReferenceException
 private static void exercise5_retryLogicForStale() throws InterruptedException {
     System.out.println("5️⃣ Pro – Retry logic for StaleElementReferenceException");

     driver.get("https://the-internet.herokuapp.com/dynamic_controls");

     By removeAddBtn = By.cssSelector("#checkbox-example button");

     // Use our retry click helper
     clickWithRetry(removeAddBtn, 3);

     // Wait and click again to show it works multiple times
     Thread.sleep(2000);
     clickWithRetry(removeAddBtn, 3);

     System.out.println("--------------------------------------------------\n");
 }

 /**
  * Helper: try to click an element up to maxAttempts times.
  * Retries on StaleElementReferenceException and TimeoutException.
  */
 public static void clickWithRetry(By locator, int maxAttempts) {
     int attempts = 0;
     while (attempts < maxAttempts) {
         try {
             attempts++;
             System.out.println("Attempt #" + attempts + " to click: " + locator);

             WebElement el = wait.until(
                     ExpectedConditions.elementToBeClickable(locator)
             );
             el.click();
             System.out.println("✅ Click succeeded on attempt #" + attempts);
             return;

         } catch (StaleElementReferenceException e) {
             System.out.println("⚠️ StaleElementReferenceException on attempt #" + attempts);
             if (attempts == maxAttempts) {
                 System.out.println("❌ Failed after " + maxAttempts + " attempts due to stale element.");
             }
         } catch (TimeoutException e) {
             System.out.println("⏰ Timeout waiting for click on attempt #" + attempts);
             if (attempts == maxAttempts) {
                 System.out.println("❌ Failed after " + maxAttempts + " attempts due to timeout.");
             }
         }
     }
 }
}
