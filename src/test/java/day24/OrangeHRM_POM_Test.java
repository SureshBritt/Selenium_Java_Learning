package day24;



import day24PracticeSolution.base.BaseClass;
import day24PracticeSolution.core.ExcelUtil;
import day24PracticeSolution.core.ExtentManager;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import day24.pages.HomePage;
import day24.pages.LoginPage;

public class OrangeHRM_POM_Test extends BaseClass {

    @DataProvider(name = "loginData", parallel = true)
    public Object[][] loginData() throws Exception {
        try (ExcelUtil ex = new ExcelUtil("testdata/LoginData.xlsx")) {
            return ex.readAs2D("Logins", true); // username,password
        }
    }

    @Test(dataProvider = "loginData", groups = {"smoke"})
    public void loginAndLogout(String user, String pass) {
        ExtentManager.getTest().info("Logging in as: " + user);
        LoginPage lp = new LoginPage(driver);
        Assert.assertTrue(lp.isAt(), "Login page should be visible");
        lp.login(user, pass);

        HomePage hp = new HomePage(driver);
        Assert.assertTrue(hp.isAt(), "Dashboard should be visible after login");

        hp.logout();
        Assert.assertTrue(lp.isAt(), "Back to Login page after logout");
    }
}
