package day19;

//package your.package.name;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.time.Duration;

public class RelativeLocatorsPractice {

 public static void main(String[] args) throws InterruptedException {
     System.out.println("=== Relative Locators Practice ===\n");

     WebDriverManager.chromedriver().setup();
     WebDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

     try {
         exercise1_usernameBelowLabel(driver);
         exercise2_loginBelowPassword(driver);
         exercise3_checkboxToLeftOfRemember(driver);
         exercise4_combineBelowRight(driver);
         exercise5_automationBookstore(driver);
     } finally {
         Thread.sleep(2000);
         driver.quit();
         System.out.println("\n✅ Practice completed. Browser closed.");
     }
 }

 // 1️⃣ Locate username field below the “Username” label
 private static void exercise1_usernameBelowLabel(WebDriver driver) {
     System.out.println("1️⃣ Locate username field below 'Username' label");

     driver.get("https://opensource-demo.orangehrmlive.com/");

     WebElement usernameLabel = driver.findElement(By.xpath("//label[text()='Username']"));
     WebElement usernameField = driver.findElement(with(By.tagName("input")).below(usernameLabel));

     usernameField.sendKeys("Admin");
     System.out.println("Username field located using below(): " + usernameField.getAttribute("name"));
     System.out.println("--------------------------------------------------\n");
 }

 // 2️⃣ Find the “Login” button below the password field
 private static void exercise2_loginBelowPassword(WebDriver driver) {
     System.out.println("2️⃣ Locate 'Login' button below password field");

     WebElement passwordField = driver.findElement(By.name("password"));
     WebElement loginBtn = driver.findElement(with(By.tagName("button")).below(passwordField));

     System.out.println("Button text: " + loginBtn.getText());
     System.out.println("--------------------------------------------------\n");
 }

 // 3️⃣ Locate checkbox toLeftOf() label “Remember Me”
 private static void exercise3_checkboxToLeftOfRemember(WebDriver driver) {
     System.out.println("3️⃣ Locate checkbox toLeftOf 'Remember Me' label");

     WebElement rememberLabel = driver.findElement(By.xpath("//div[@class='orangehrm-login-forgot']/p/preceding::p[1]"));
     // OR adjust for custom checkbox if layout changes
     try {
         WebElement checkbox = driver.findElement(with(By.tagName("input")).toLeftOf(rememberLabel));
         System.out.println("Checkbox found toLeftOf label: " + checkbox.getTagName());
     } catch (NoSuchElementException e) {
         System.out.println("Checkbox locator may differ on updated OrangeHRM UI.");
     }

     System.out.println("--------------------------------------------------\n");
 }

 // 4️⃣ Bonus 🎯 – Combine below() + toRightOf() to find a unique element
 private static void exercise4_combineBelowRight(WebDriver driver) {
     System.out.println("4️⃣ Bonus 🎯 Combine below() + toRightOf()");

     driver.get("https://www.w3schools.com/html/html_forms.asp");

     WebElement labelFirstName = driver.findElement(By.xpath("//label[text()='First name:']"));
     WebElement labelLastName = driver.findElement(By.xpath("//label[text()='Last name:']"));

     // Combine relative locators: find input that is below first name label and toRightOf last name label
     WebElement input = driver.findElement(with(By.tagName("input")).toRightOf(labelLastName).below(labelFirstName));

     System.out.println("Found element using combined below()+toRightOf(): " + input.getAttribute("name"));
     System.out.println("--------------------------------------------------\n");
 }

 // 5️⃣ Pro – On automationbookstore.dev → print title of a book near the search bar
 private static void exercise5_automationBookstore(WebDriver driver) throws InterruptedException {
     System.out.println("5️⃣ Pro – Find book near the search bar on automationbookstore.dev");

     driver.get("https://automationbookstore.dev/");
     Thread.sleep(2000);

     WebElement searchBar = driver.findElement(By.id("searchBar"));

     // Find first book element near the search bar (below or right)
     WebElement nearbyBook = driver.findElement(
             with(By.cssSelector(".book")).below(searchBar)
     );

     String bookTitle = nearbyBook.getText();
     System.out.println("Book title near search bar: " + bookTitle);
     System.out.println("--------------------------------------------------\n");
 }
}

