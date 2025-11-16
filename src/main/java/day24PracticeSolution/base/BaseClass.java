package day24PracticeSolution.base;



import com.aventstack.extentreports.ExtentTest;
import day24PracticeSolution.core.DriverFactory;
import day24PracticeSolution.core.ConfigReader;
import day24PracticeSolution.core.ExtentManager;
import day24PracticeSolution.core.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BaseClass {
    protected WebDriver driver;
    protected Logger log = LogManager.getLogger(getClass());
    protected ExtentTest test;

    @Parameters({"browser", "baseUrl"})
    @BeforeClass
    public void setUp(@Optional String browserParam,
                      @Optional String urlParam) {
        String browser = browserParam != null ? browserParam : ConfigReader.get("browser");
        String baseUrl = urlParam != null ? urlParam : ConfigReader.get("baseUrl");

        DriverFactory.initDriver(browser);
        driver = DriverFactory.getDriver();
        driver.get(baseUrl);

        test = ExtentManager.createTest(getClass().getSimpleName());
        log.info("Started {} on {} → {}", getClass().getSimpleName(), browser, baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void addScreenshotOnFailure(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String path = ScreenshotUtil.capturePage(driver,
                    "artifacts/" + result.getMethod().getMethodName());
            ExtentManager.getTest().fail(result.getThrowable())
                         .addScreenCaptureFromPath(path);
            log.error("Test failed: {} (screenshot saved at {})",
                      result.getMethod().getMethodName(), path);
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        ExtentManager.flush();
        DriverFactory.quitDriver();
    }
}

