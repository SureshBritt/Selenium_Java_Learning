package day14;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class JavaScriptExecutorDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
driver.get("https://www.selenium.dev/");
JavascriptExecutor js = (JavascriptExecutor) driver;
// Scroll down
        js.executeScript("window.scrollBy(0, 800)");
        Thread.sleep(2000);
// Scroll up
        js.executeScript("window.scrollBy(0, -400)");
        Thread.sleep(2000);
// Scroll to bottom
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(2000);
// Scroll to specific element
        WebElement footer = driver.findElement(By.cssSelector("footer"));
        js.executeScript("arguments[0].scrollIntoView(true);", footer);
System.out.println("Scrolling actions completed!");
        driver.quit();
    }
}
