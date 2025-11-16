package day19;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.with;
import io.github.bonigarcia.wdm.WebDriverManager;
public class RelativeLocatorDemo {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
driver.get("https://automationbookstore.dev/"); // sample site
WebElement searchBox = driver.findElement(By.id("searchBar"));
        WebElement book = driver.findElement(with(By.className("ui-li-thumb"))
                                      .below(searchBox)
                                      .toRightOf(driver.findElement(By.id("pid3_price"))));
System.out.println("Book found: " + book.getText());
        driver.quit();
    }
}
