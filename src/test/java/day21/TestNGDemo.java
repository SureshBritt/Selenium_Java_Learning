package day21;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;
public class TestNGDemo {
WebDriver driver;
@BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
@Test
    public void verifyTitle() {
        driver.get("https://www.selenium.dev/");
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        Assert.assertTrue(title.contains("Selenium"), "Title verification failed!");
    }
@AfterClass
    public void tearDown() {
        driver.quit();
        System.out.println("Browser closed successfully!");
    }
}
