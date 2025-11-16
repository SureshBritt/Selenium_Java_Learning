package day24PracticeSolution.core;



import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Objects;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> TL = new ThreadLocal<>();

    public static void initDriver(String browser) {
        if (Objects.nonNull(TL.get())) return;

        switch (browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                TL.set(new FirefoxDriver());
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                TL.set(new EdgeDriver());
                break;
            default:
                WebDriverManager.chromedriver().setup();
                TL.set(new ChromeDriver());
        }
        TL.get().manage().window().maximize();
    }

    public static WebDriver getDriver() {
        return TL.get();
    }

    public static void quitDriver() {
        if (Objects.nonNull(TL.get())) {
            TL.get().quit();
            TL.remove();
        }
    }
}

