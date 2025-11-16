package day14;

//package your.package.name;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class JavaScriptExecutorPractice {

 private static WebDriver driver;
 private static JavascriptExecutor js;

 public static void main(String[] args) throws InterruptedException {

     System.out.println("=== JavaScriptExecutor Practice ===\n");

     WebDriverManager.chromedriver().setup();
     driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

     js = (JavascriptExecutor) driver;

     try {
         exercise1_scrollPage();
         exercise2_clickHiddenButton();
         exercise3_setTextUsingJS();
         exercise4_highlightAllLinks();
         exercise5_fetchPageDetails();
     } finally {
         Thread.sleep(2000);
         driver.quit();
         System.out.println("\n✅ Practice completed. Browser closed.");
     }
 }

 // 1️⃣ Scroll down and up on selenium.dev
 private static void exercise1_scrollPage() throws InterruptedException {
     System.out.println("1️⃣ Scroll down and up on selenium.dev");

     driver.get("https://www.selenium.dev/");
     Thread.sleep(2000);

     // Scroll down by 1000 pixels
     js.executeScript("window.scrollBy(0, 1000);");
     System.out.println("Scrolled down 1000px...");
     Thread.sleep(2000);

     // Scroll up by 1000 pixels
     js.executeScript("window.scrollBy(0, -1000);");
     System.out.println("Scrolled back up 1000px.");
     Thread.sleep(2000);

     // Scroll to bottom and top
     js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
     System.out.println("Scrolled to bottom of the page...");
     Thread.sleep(2000);

     js.executeScript("window.scrollTo(0, 0);");
     System.out.println("Scrolled to top of the page...");
     System.out.println("--------------------------------------------------\n");
 }

 // 2️⃣ Click a hidden button using JavaScript
 private static void exercise2_clickHiddenButton() throws InterruptedException {
     System.out.println("2️⃣ Click a hidden button using JavaScript");

     driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
     Thread.sleep(1000);

     WebElement addButton = driver.findElement(By.xpath("//button[text()='Add Element']"));

     // Hide the button using JS first (simulate hidden element)
     js.executeScript("arguments[0].style.display='none';", addButton);
     System.out.println("Button is now hidden.");

     // Click hidden button using JS
     js.executeScript("arguments[0].click();", addButton);
     System.out.println("Clicked hidden button using JS.");
     System.out.println("--------------------------------------------------\n");
 }

 // 3️⃣ Set text in input field using JS
 private static void exercise3_setTextUsingJS() throws InterruptedException {
     System.out.println("3️⃣ Set text in input field using JS instead of sendKeys()");

     driver.get("https://the-internet.herokuapp.com/login");
     Thread.sleep(1000);

     WebElement username = driver.findElement(By.id("username"));
     WebElement password = driver.findElement(By.id("password"));

     // Set text using JavaScript
     js.executeScript("arguments[0].value='admin_user';", username);
     js.executeScript("arguments[0].value='SuperSecret';", password);

     // Optionally, click login button using JS
     WebElement loginBtn = driver.findElement(By.cssSelector("button.radius"));
     js.executeScript("arguments[0].click();", loginBtn);

     System.out.println("Text entered and button clicked using JS.");
     Thread.sleep(2000);
     System.out.println("--------------------------------------------------\n");
 }

 // 4️⃣ Bonus – Highlight all <a> tags using JS loop
 private static void exercise4_highlightAllLinks() throws InterruptedException {
     System.out.println("4️⃣ Bonus 🎯 – Highlight all <a> tags on the page");

     driver.get("https://www.selenium.dev/");
     Thread.sleep(2000);

     // JavaScript loop to highlight all links
     js.executeScript(
             "let links = document.getElementsByTagName('a');" +
             "for(let i=0; i<links.length; i++) {" +
             "  links[i].style.border='2px solid red';" +
             "  links[i].style.background='yellow';" +
             "}"
     );

     System.out.println("All <a> tags highlighted in red/yellow using JS.");
     Thread.sleep(3000);
     System.out.println("--------------------------------------------------\n");
 }

 // 5️⃣ Pro – Fetch page title, URL, and total links count using JS
 private static void exercise5_fetchPageDetails() {
     System.out.println("5️⃣ Pro – Fetch title, URL, and total links count using JS");

     driver.get("https://www.selenium.dev/");

     String title = (String) js.executeScript("return document.title;");
     String url = (String) js.executeScript("return document.URL;");
     Long linkCount = (Long) js.executeScript("return document.getElementsByTagName('a').length;");

     System.out.println("Page Title: " + title);
     System.out.println("Page URL: " + url);
     System.out.println("Total <a> links found: " + linkCount);
     System.out.println("--------------------------------------------------\n");
 }
}
