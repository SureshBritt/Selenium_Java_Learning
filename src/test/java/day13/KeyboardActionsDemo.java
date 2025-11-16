package day13;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Keys;
public class KeyboardActionsDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
driver.get("https://www.google.com/");
        WebElement searchBox = driver.findElement(By.name("q"));
Actions act = new Actions(driver);
        act.click(searchBox)
           .keyDown(Keys.SHIFT)
           .sendKeys("selenium automation")
           .keyUp(Keys.SHIFT)
           .sendKeys(Keys.ENTER)
           .perform();
System.out.println("Keyboard actions using Actions class done!");
        driver.quit();
    }
}
