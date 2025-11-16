package day2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class LocatorDemo {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
driver.get("https://www.saucedemo.com/");
// Locate elements using different locators
        WebElement username = driver.findElement(By.id("user-name"));
        WebElement password = driver.findElement(By.name("password"));
        WebElement loginBtn = driver.findElement(By.className("btn_action"));
// Actions
        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginBtn.click();
System.out.println("Login performed successfully!");
driver.quit();
    }
}
