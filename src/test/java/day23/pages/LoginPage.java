package day23.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
public class LoginPage {
WebDriver driver;
// Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
// Locators
    @FindBy(name = "username")
    WebElement txtUsername;
@FindBy(name = "password")
    WebElement txtPassword;
@FindBy(css = "button[type='submit']")
    WebElement btnLogin;
// Actions (Methods)
    public void enterUsername(String uname) {
        txtUsername.sendKeys(uname);
    }
public void enterPassword(String pwd) {
        txtPassword.sendKeys(pwd);
    }
public void clickLogin() {
        btnLogin.click();
    }
public void login(String uname, String pwd) {
        txtUsername.sendKeys(uname);
        txtPassword.sendKeys(pwd);
        btnLogin.click();
    }
}

