package day24.pages;



import day24PracticeSolution.core.WaitUtil;
import org.openqa.selenium.*;

public class LoginPage {
    private final WebDriver driver;
    private final WaitUtil wait;

    private final By user = By.name("username");
    private final By pass = By.name("password");
    private final By loginBtn = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }

    public boolean isAt() {
        return !driver.findElements(loginBtn).isEmpty();
    }

    public void login(String u, String p) {
        wait.visible(user).clear();
        driver.findElement(user).sendKeys(u);
        driver.findElement(pass).clear();
        driver.findElement(pass).sendKeys(p);
        wait.clickable(loginBtn).click();
    }
}

