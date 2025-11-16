// src/test/java/tests/LoginDPTest.java
package day22;

import dataproviders.LoginDP;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import util.ExcelUtil;

import java.time.Duration;

public class LoginDPTest {

    private WebDriver driver;

    @Parameters({"baseUrl"}) // 3) URL via XML
    @BeforeMethod
    public void setUp(@Optional("https://www.saucedemo.com/") String baseUrl) {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() { if (driver != null) driver.quit(); }

    // 1) DataProvider with 3 creds (hardcoded)
    @Test(dataProvider = "hardLogins", dataProviderClass = LoginDP.class, groups = {"smoke"})
    public void login_withHardcodedDP(String user, String pass) {
        doLogin(user, pass);
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("swag"), "Title should indicate login result page");
    }

    // 2) Excel DataProvider; 5) Write back result
    @Test(dataProvider = "excelLogins", dataProviderClass = LoginDP.class, groups = {"regression"})
    public void login_withExcelDP(String user, String pass) throws Exception {
        boolean ok = doLogin(user, pass);
        // Write back to Excel in a results column (col index 2 = third column)
        try (ExcelUtil ex = new ExcelUtil("testdata/LoginData.xlsx")) {
            int rowIdx = findRowIndex(ex, "Logins", user); // finds row by username
            if (rowIdx >= 0) ex.setCell("Logins", rowIdx, 2, ok ? "PASS" : "FAIL");
        }
    }

    // 5) Pro: SoftAssert multiple checkpoints (also parameterized URL via DP)
    @Test(dataProvider = "loginUrlAndCreds", dataProviderClass = LoginDP.class, groups = {"regression"})
    public void login_softAssert_multiChecks(String url, String user, String pass) {
        // already navigated in @BeforeMethod to baseUrl; navigate again if DP url differs
        if (!driver.getCurrentUrl().startsWith(url)) driver.get(url);

        SoftAssert sa = new SoftAssert();
        sa.assertTrue(driver.findElement(By.id("user-name")).isDisplayed(), "Username visible");
        sa.assertTrue(driver.findElement(By.id("password")).isDisplayed(), "Password visible");

        boolean ok = doLogin(user, pass);
        sa.assertTrue(ok, "Login outcome expected to be success for certain users");

        // Example more checks (page contains products grid or error message)
        boolean hasInventory = driver.getPageSource().contains("inventory_container");
        boolean hasError = driver.getPageSource().toLowerCase().contains("epic sadface");
        sa.assertTrue(hasInventory || hasError, "Either inventory grid or an error should appear");

        sa.assertAll();
    }

    // ----- helpers -----
    private boolean doLogin(String user, String pass) {
        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("user-name")).sendKeys(user);
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(pass);
        driver.findElement(By.id("login-button")).click();
        // simple heuristic
        return driver.getCurrentUrl().contains("inventory");
    }

    private int findRowIndex(ExcelUtil ex, String sheet, String username) throws Exception {
        int rows = ex.getRowCount(sheet);
        for (int i = 1; i < rows; i++) { // skip header
            if (username.equalsIgnoreCase(ex.getCell(sheet, i, 0))) return i;
        }
        return -1;
    }
}
