package day5;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class BrowserCommandsDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
// Open Google
        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());
// Navigate to another page
        driver.navigate().to("https://www.selenium.dev/");
        Thread.sleep(2000);
        System.out.println("Title after navigation: " + driver.getTitle());
// Back → Forward → Refresh
        driver.navigate().back();
        Thread.sleep(1000);
        driver.navigate().forward();
        Thread.sleep(1000);
        driver.navigate().refresh();

driver.quit();
    }
}
