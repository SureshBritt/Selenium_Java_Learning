package day25.base;

import org.testng.annotations.*;
import day25.core.DriverFactory;
public class BaseTest {
@Parameters("browser")
    @BeforeMethod
    public void setup(String browser) {
        DriverFactory.initDriver(browser);
    }
@AfterMethod
    public void teardown() {
        DriverFactory.quitDriver();
    }
}

