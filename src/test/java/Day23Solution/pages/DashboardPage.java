package Day23Solution.pages;



import org.openqa.selenium.*;

public class DashboardPage {
    private final WebDriver driver;

    private final By pimMenu = By.xpath("//span[text()='PIM']/ancestor::a");
    private final By recordsFoundLabel = By.xpath("//span[contains(normalize-space(),'Records Found')]");
    private final By recordsCount = By.xpath("//span[contains(normalize-space(),'Records Found')]/preceding-sibling::span");

    public DashboardPage(WebDriver driver) { this.driver = driver; }

    public int navigateToPIMAndGetEmployeeCount() {
        driver.findElement(pimMenu).click();
        // After PIM loads, “<number> Records Found” appears
        String count = driver.findElement(recordsCount).getText().trim();
        try { return Integer.parseInt(count); }
        catch (NumberFormatException e) { return -1; }
    }
}

