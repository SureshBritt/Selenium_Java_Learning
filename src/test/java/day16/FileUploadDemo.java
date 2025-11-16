package day16;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class FileUploadDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
driver.get("https://the-internet.herokuapp.com/upload");
WebElement uploadInput = driver.findElement(By.id("file-upload"));
        uploadInput.sendKeys("C:\\Users\\Suresh\\Documents\\resume.pdf");
driver.findElement(By.id("file-submit")).click();
        Thread.sleep(2000);
String message = driver.findElement(By.tagName("h3")).getText();
        System.out.println("Upload Status: " + message);
driver.quit();
    }
}
