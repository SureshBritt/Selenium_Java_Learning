package Day23Solution.pages;



import org.openqa.selenium.*;

public class HomePage {
    private final WebDriver driver;

    // User menu → Logout
    private final By userMenu = By.cssSelector("p.oxd-userdropdown-name");
    private final By logoutLink = By.xpath("//a[normalize-space()='Logout']");

    // Dashboard header marker
    private final By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");

    public HomePage(WebDriver driver) { this.driver = driver; }

    public boolean isAt() {
        return driver.findElements(dashboardHeader).size() > 0;
    }

    public void openUserMenu() {
        driver.findElement(userMenu).click();
    }

    public void logout() {
        openUserMenu();
        driver.findElement(logoutLink).click();
    }
}

