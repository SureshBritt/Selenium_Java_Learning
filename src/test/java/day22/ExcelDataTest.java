package day22;
import org.testng.annotations.*;
import utilities.ExcelUtils;
public class ExcelDataTest {
@DataProvider(name = "excelData")
    public Object[][] provideExcelData() throws Exception {
        return ExcelUtils.getData("C:\\TestData\\LoginData.xlsx", "Sheet1");
    }
@Test(dataProvider = "excelData")
    public void testLogin(String username, String password) {
        System.out.println("Username: " + username + " | Password: " + password);
    }
}
