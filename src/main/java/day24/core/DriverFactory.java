package day24.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class DriverFactory {
public static WebDriver driver;
public static WebDriver initDriver(String browser) {
if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
} else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }
driver.manage().window().maximize();
        return driver;
    }
public static WebDriver getDriver() {
        return driver;
    }
public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}

