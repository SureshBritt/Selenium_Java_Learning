package day25.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class DriverFactory {
private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
public static WebDriver initDriver(String browser) {
if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            tlDriver.set(new ChromeDriver());
} else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            tlDriver.set(new EdgeDriver());
        }
getDriver().manage().window().maximize();
        return getDriver();
    }
public static WebDriver getDriver() {
        return tlDriver.get();
    }
public static void quitDriver() {
        getDriver().quit();
        tlDriver.remove();
    }
}
