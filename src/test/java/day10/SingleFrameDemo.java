package day10;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class SingleFrameDemo {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
// Switch to frame by ID
        driver.switchTo().frame("frm2");
WebElement textbox = driver.findElement(By.id("firstName"));
        textbox.sendKeys("Suresh Frame Test");
// Switch back to main page
        driver.switchTo().defaultContent();
System.out.println("Frame text entered successfully!");
        driver.quit();
    }
}
