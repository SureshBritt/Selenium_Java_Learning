package day23.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
public class HomePage {
WebDriver driver;
public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
@FindBy(css = "img.oxd-userdropdown-img")
    WebElement profileIcon;
@FindBy(xpath = "//a[text()='Logout']")
    WebElement linkLogout;
public void logout() {
        profileIcon.click();
        linkLogout.click();
    }
public boolean isProfileVisible() {
        return profileIcon.isDisplayed();
    }
}

