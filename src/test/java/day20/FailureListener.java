package day20;

//===== File: FailureListener.java =====

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.nio.file.Path;

public class FailureListener implements ITestListener {

 @Override
 public void onTestFailure(ITestResult result) {
     try {
         Object instance = result.getInstance();
         if (!(instance instanceof BaseTest)) return;

         BaseTest test = (BaseTest) instance;
         WebDriver driver = test.getDriver();
         String method = result.getMethod().getMethodName();

         Path folder = test.ensureTestFolder(method + "_FAIL");
         // Screenshot + SEVERE logs in the same folder
         File shot = test.takeScreenshot(folder.resolve("failure_screenshot").toString());
         File logs = test.saveSevereConsoleLogs(folder.resolve("browser_severe").toString());

         System.out.println("❗ Failure artifacts:");
         System.out.println("  - Screenshot: " + shot.getAbsolutePath());
         System.out.println("  - Console (SEVERE): " + logs.getAbsolutePath());
     } catch (Exception e) {
         System.out.println("FailureListener error: " + e.getMessage());
     }
 }
}

