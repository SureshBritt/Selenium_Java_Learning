package Day23Solution.pages;



import org.openqa.selenium.*;

public class LoginPage {
    private final WebDriver driver;
    private final By user = By.name("username");
    private final By pass = By.name("password");
    private final By loginBtn = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) { this.driver = driver; }

    public boolean isAt() {
        return driver.findElements(loginBtn).size() > 0;
    }

    public void login(String username, String password) {
        driver.findElement(user).clear();
        driver.findElement(user).sendKeys(username);
        driver.findElement(pass).clear();
        driver.findElement(pass).sendKeys(password);
        driver.findElement(loginBtn).click();
    }
}

