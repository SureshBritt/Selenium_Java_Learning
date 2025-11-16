package day18;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class ShadowDomDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
driver.get("chrome://downloads/"); // native shadow DOM page
// Step 1: Access the shadow root
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement shadowHost = driver.findElement(By.tagName("downloads-manager"));
WebElement shadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost);
// Step 2: Navigate deeper (to <downloads-toolbar>)
        WebElement toolbar = (WebElement) js.executeScript(
            "return arguments[0].querySelector('downloads-toolbar')", shadowRoot);
WebElement toolbarShadow = (WebElement) js.executeScript("return arguments[0].shadowRoot", toolbar);
WebElement crButton = (WebElement) js.executeScript(
            "return arguments[0].querySelector('cr-toolbar#toolbar')", toolbarShadow);
System.out.println("Toolbar found: " + crButton.isDisplayed());
        driver.quit();
    }
}
