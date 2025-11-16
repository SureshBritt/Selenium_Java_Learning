package day8;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;
public class StaticDropdownDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
WebElement courseDropdown = driver.findElement(By.id("course"));
        Select select = new Select(courseDropdown);
select.selectByVisibleText("Java");
        Thread.sleep(1000);
select.selectByValue("net");
        Thread.sleep(1000);
select.selectByIndex(3);
System.out.println("All dropdown selections performed successfully.");
        driver.quit();
    }
}
