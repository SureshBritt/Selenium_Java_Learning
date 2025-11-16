package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.List;

public class Day2_LocatorsPractice {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== 🧠 Day 2 – Selenium Locators Practice ===\n");

        // Setup Chrome WebDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 1️⃣ Exercise 1 – Locate username, password & login button
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(2000);

        System.out.println("1️⃣ Locate username, password, and login button using id & name:");
        WebElement username = driver.findElement(By.name("username"));
        WebElement password = driver.findElement(By.name("password"));
        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));

        System.out.println("✅ Username field found: " + (username != null));
        System.out.println("✅ Password field found: " + (password != null));
        System.out.println("✅ Login button found: " + (loginBtn != null));

        // 2️⃣ Exercise 2 – Get “Forgot your password?” text
        // As Forgot your password is not an anchor tag we took other example.
        System.out.println("\n2️⃣ Get 'Forgot your password?' using linkText & partialLinkText:");
        WebElement forgotFull = driver.findElement(By.linkText("OrangeHRM, Inc"));
        WebElement forgotPartial = driver.findElement(By.partialLinkText("Inc"));
        System.out.println("Full Link Text → " + forgotFull.getText());
        System.out.println("Partial Link Text → " + forgotPartial.getText());

        // 3️⃣ Exercise 3 – Count total <input> tags
        System.out.println("\n3️⃣ Count total number of <input> tags:");
        List<WebElement> inputs = driver.findElements(By.tagName("input"));
        System.out.println("Total <input> elements: " + inputs.size());

        // 4️⃣ Bonus 🎯 – Locate same elements using CSS Selector & XPath
        System.out.println("\n4️⃣ Bonus 🎯 Locate using CSS Selector & XPath:");
        WebElement userCSS = driver.findElement(By.cssSelector("input[name='username']"));
        WebElement passCSS = driver.findElement(By.cssSelector("input[name='password']"));
        WebElement loginXPath = driver.findElement(By.xpath("//button[@type='submit']"));

        System.out.println("Username (CSS) found: " + (userCSS != null));
        System.out.println("Password (CSS) found: " + (passCSS != null));
        System.out.println("Login (XPath) found: " + (loginXPath != null));

        // Clean up
        Thread.sleep(2000);
        driver.quit();
    }
}
