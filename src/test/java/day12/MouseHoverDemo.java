package day12;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import io.github.bonigarcia.wdm.WebDriverManager;
public class MouseHoverDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
driver.get("https://www.browserstack.com/");
WebElement products = driver.findElement(By.id("products-dd-toggle"));
        Actions actions = new Actions(driver);
        actions.moveToElement(products).perform();
Thread.sleep(2000);
        System.out.println("Hovered on Products menu!");
driver.quit();
    }
}
