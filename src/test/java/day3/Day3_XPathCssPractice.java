package day3;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Day3_XPathCssPractice {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== 🧠 Day 3 – XPath & CSS Selector Practice ===\n");

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(2000);

        // 1️⃣ Exercise 1 – Locate username, password, login button using XPath
        System.out.println("1️⃣ XPath for username, password, login button:");
        WebElement usernameXpath = driver.findElement(By.xpath("//input[@name='username']"));
        WebElement passwordXpath = driver.findElement(By.xpath("//input[@name='password']"));
        WebElement loginBtnXpath = driver.findElement(By.xpath("//button[@type='submit']"));

        System.out.println("Username (XPath) displayed? " + usernameXpath.isDisplayed());
        System.out.println("Password (XPath) displayed? " + passwordXpath.isDisplayed());
        System.out.println("Login Btn (XPath) displayed? " + loginBtnXpath.isDisplayed());

        // 2️⃣ Exercise 2 – Locate “Forgot your password?” using contains() in XPath
        //we are going to use another Anchor link 
        System.out.println("\n2️⃣ Using contains() in XPath for 'Forgot your password?' link:");
        WebElement forgotLinkContains = driver.findElement(
                By.xpath("//a[contains(text(),'Inc')]")
        );
        System.out.println("Link text -> " + forgotLinkContains.getText());

        // 3️⃣ Exercise 3 – Locate same elements using CSS Selectors
        System.out.println("\n3️⃣ CSS Selectors for username, password, login button:");
        WebElement usernameCss = driver.findElement(By.cssSelector("input[name='username']"));
        WebElement passwordCss = driver.findElement(By.cssSelector("input[name='password']"));
        WebElement loginBtnCss = driver.findElement(By.cssSelector("button[type='submit']"));

        System.out.println("Username (CSS) displayed? " + usernameCss.isDisplayed());
        System.out.println("Password (CSS) displayed? " + passwordCss.isDisplayed());
        System.out.println("Login Btn (CSS) displayed? " + loginBtnCss.isDisplayed());

        // Also show counting inputs with tagName (extra practice)
        List<WebElement> inputs = driver.findElements(By.tagName("input"));
        System.out.println("Total <input> elements on the page: " + inputs.size());

        // 4️⃣ Exercise 4 (Bonus) – following-sibling + nth-child()
        System.out.println("\n4️⃣ Bonus 🎯 – following-sibling & nth-child() examples:");

        // XPath using following-sibling: div in form
        WebElement loginFollowingSibling = driver.findElement(
                By.xpath("//div[@class='oxd-form-row']/following-sibling::div")
        );
        System.out.println("Login (following-sibling XPath) displayed? " + loginFollowingSibling.isDisplayed());

        // CSS nth-child() – example from login form structure
        // (This is just to practice syntax; exact child index may vary with DOM changes)
        WebElement loginNthChildCss = driver.findElement(
                By.cssSelector("div.orangehrm-login-form div:nth-child(5)")
        );
        System.out.println("Login (nth-child CSS) displayed? " + loginNthChildCss.isDisplayed());

        // 5️⃣ Exercise 5 (Pro) – 3 dynamic XPath examples
        System.out.println("\n5️⃣ Pro – Dynamic XPath examples (starts-with, and, text()):");

        // starts-with()
        WebElement userStartsWith = driver.findElement(
                By.xpath("//input[starts-with(@name,'user')]")
        );
        System.out.println("starts-with(@id,'txtUser') -> found? " + userStartsWith.isDisplayed());

        // and
        WebElement userAndCondition = driver.findElement(
                By.xpath("//input[@type='password' and @name='password']")
        );
        System.out.println("@type='password' AND @name='password' -> found? " + userAndCondition.isDisplayed());

        // text()
        WebElement forgotTextExact = driver.findElement(
                By.xpath("//a[text()='OrangeHRM, Inc']")
        );
        System.out.println("text()='OrangeHRM, Inc' -> " + forgotTextExact.getText());

        Thread.sleep(2000);
        driver.quit();
    }
}
