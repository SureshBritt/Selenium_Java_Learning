package day23.test;

import day23.base.BaseClass;
import day23.pages.LoginPage;
import day23.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class LoginTest extends BaseClass {
@Test
    public void validateLogin() {
        driver.get("https://opensource-demo.orangehrmlive.com/");
LoginPage login = new LoginPage(driver);
        HomePage home = new HomePage(driver);
login.login("Admin", "admin123");
Assert.assertTrue(home.isProfileVisible(), "Login Failed!");
        System.out.println("Login Successful!");
    }
}
