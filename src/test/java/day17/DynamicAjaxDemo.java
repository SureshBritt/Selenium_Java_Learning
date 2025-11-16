package day17;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
public class DynamicAjaxDemo {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");
driver.findElement(By.xpath("//div[@id='start']/button")).click();
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='finish']/h4"))
        );
System.out.println("Message: " + message.getText());
        driver.quit();
    }
}
