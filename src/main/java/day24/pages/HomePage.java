package day24.pages;



import day24PracticeSolution.core.WaitUtil;
import org.openqa.selenium.*;

public class HomePage {
    private final WebDriver driver;
    private final WaitUtil wait;

    private final By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");
    private final By userMenu = By.cssSelector("p.oxd-userdropdown-name");
    private final By logoutLink = By.xpath("//a[normalize-space()='Logout']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }

    public boolean isAt() { return !driver.findElements(dashboardHeader).isEmpty(); }

    public void logout() {
        wait.clickable(userMenu).click();
        wait.clickable(logoutLink).click();
    }
}

