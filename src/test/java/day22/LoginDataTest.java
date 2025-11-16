package day22;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;
public class LoginDataTest {
WebDriver driver;
@BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
@Test(dataProvider = "loginCredentials")
    public void loginTest(String username, String password) throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(5000);        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
System.out.println("Login attempted with → " + username + " / " + password);
    }

@DataProvider(name = "loginCredentials")
    public Object[][] credentials() {
        return new Object[][] {
            {"Admin", "admin123"},
            {"WrongUser", "test123"}
        };
    }
@AfterClass
    public void teardown() {
        driver.quit();
    }
}
