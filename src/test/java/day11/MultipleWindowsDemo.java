package day11;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.Set;
public class MultipleWindowsDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
driver.get("https://the-internet.herokuapp.com/windows");
        System.out.println("Main Window Title: " + driver.getTitle());
// Click link to open new window
        driver.findElement(By.linkText("Click Here")).click();
// Get all window handles
        String mainWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
// Loop through each handle
        for (String win : allWindows) {
            if (!win.equals(mainWindow)) {
                driver.switchTo().window(win);
                System.out.println("Child Window Title: " + driver.getTitle());
                Thread.sleep(2000);
                driver.close(); // close child
            }
        }
// Back to main
        driver.switchTo().window(mainWindow);
        System.out.println("Back to Main Window: " + driver.getTitle());
driver.quit();
    }
}
