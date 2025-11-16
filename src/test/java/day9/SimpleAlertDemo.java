package day9;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class SimpleAlertDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
driver.get("https://the-internet.herokuapp.com/javascript_alerts");
driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
Alert alert = driver.switchTo().alert();
        System.out.println("Alert text: " + alert.getText());
alert.accept(); // Click OK
        System.out.println("Simple alert handled successfully!");
driver.quit();
    }
}
