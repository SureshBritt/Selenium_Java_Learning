package day21;



import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class DemoTestNG {

    private WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    // 1) Verify page title
    @Test(groups = {"smoke"}, description = "Verify Selenium home page title")
    public void verifyHomePageTitle() {
        driver.get("https://www.selenium.dev/");
        String title = driver.getTitle();
        System.out.println("Title = " + title);
        Assert.assertTrue(title.toLowerCase().contains("selenium"), "Title should contain 'Selenium'");
    }

    // 2) Depends on the first test
    @Test(dependsOnMethods = "verifyHomePageTitle", groups = {"regression"},
          description = "Runs only if title test passed")
    public void verifyCurrentUrl() {
        String url = driver.getCurrentUrl();
        System.out.println("URL = " + url);
        Assert.assertTrue(url.startsWith("https://www.selenium.dev"), "URL should start with selenium.dev");
    }

    // 5) Pro: SoftAssert with multiple checkpoints
    @Test(dependsOnMethods = "verifyHomePageTitle", groups = {"regression"},
          description = "Validate multiple things with SoftAssert")
    public void softAssertChecks() {
        SoftAssert sa = new SoftAssert();
        sa.assertTrue(driver.getTitle().contains("Selenium"), "Title contains 'Selenium'");
        sa.assertTrue(driver.getPageSource().contains("WebDriver"), "Page has 'WebDriver' text");
        // logo candidate (selector may change; adjust if needed)
        try {
            WebElement logo = driver.findElement(By.cssSelector("a.navbar-brand, img[alt='Selenium']"));
            sa.assertTrue(logo.isDisplayed(), "Logo displayed");
        } catch (NoSuchElementException e) {
            sa.fail("Logo selector not found on page");
        }
        sa.assertAll(); // <- important!
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}

