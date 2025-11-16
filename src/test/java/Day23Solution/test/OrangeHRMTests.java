package Day23Solution.test;



import Day23Solution.base.BaseTest;
import Day23Solution.Listeners.FailureListener;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import Day23Solution.pages.*;

@Listeners(FailureListener.class)
public class OrangeHRMTests extends BaseTest {

    private LoginPage login;
    private HomePage home;
    private DashboardPage dash;

    @Test(priority = 1, groups = {"smoke"}, description = "Login and verify Dashboard")
    public void loginTest() {
        login = new LoginPage(driver);
        Assert.assertTrue(login.isAt(), "Login page should be visible");
        login.login("Admin", "admin123");

        home = new HomePage(driver);
        Assert.assertTrue(home.isAt(), "Dashboard should be visible after login");
    }

    @Test(priority = 2, dependsOnMethods = "loginTest",
          groups = {"regression"}, description = "Dashboard → PIM → read employee count")
    public void employeeCountTest() {
        dash = new DashboardPage(driver);
        int count = dash.navigateToPIMAndGetEmployeeCount();
        System.out.println("Employee count (PIM Records Found): " + count);
        SoftAssert sa = new SoftAssert();
        sa.assertTrue(count >= 0, "Count should be a non-negative integer");
        sa.assertAll();
    }

    @Test(priority = 3, dependsOnMethods = "loginTest",
          groups = {"smoke"}, description = "Logout from user menu")
    public void logoutTest() {
        home = new HomePage(driver);
        home.logout();

        // After logout, login page should be back
        login = new LoginPage(driver);
        Assert.assertTrue(login.isAt(), "Should return to Login page after logout");
    }
}

