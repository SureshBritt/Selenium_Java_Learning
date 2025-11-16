// src/test/java/dataproviders/LoginDP.java
package dataproviders;

import org.testng.annotations.DataProvider;
import util.ExcelUtil;

public class LoginDP {

    @DataProvider(name = "hardLogins", parallel = true) // 1 & 4
    public Object[][] hardLogins() {
        return new Object[][]{
            {"standard_user","secret_sauce"},
            {"locked_out_user","secret_sauce"},
            {"problem_user","secret_sauce"}
        };
    }

    @DataProvider(name = "excelLogins", parallel = true) // 2 & 4
    public Object[][] excelLogins() throws Exception {
        try (ExcelUtil ex = new ExcelUtil("testdata/LoginDatas.xlsx")) {
            return ex.readSheetAs2D("Logins", true); // skip header
        }
    }

    // Optional URL param via DataProvider (3)
    @DataProvider(name = "loginUrlAndCreds", parallel = true)
    public Object[][] loginUrlAndCreds() throws Exception {
        String url = System.getProperty("loginUrl", "https://www.saucedemo.com/");
        try (ExcelUtil ex = new ExcelUtil("testdata/LoginData.xlsx")) {
            Object[][] creds = ex.readSheetAs2D("Logins", true);
            Object[][] out = new Object[creds.length][3];
            for (int i = 0; i < creds.length; i++) {
                out[i][0] = url;
                out[i][1] = creds[i][0]; // user
                out[i][2] = creds[i][1]; // pass
            }
            return out;
        }
    }
}
