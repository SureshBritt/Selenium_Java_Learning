package day26.listeners;

import org.testng.*;
import org.testng.ITestResult;
import day26.reports.*;
import day24.utils.ScreenshotUtil;
import day24.core.DriverFactory;
import day26.reports.ExtentTestManager;
public class ExtentListener implements ITestListener {
@Override
    public void onTestStart(ITestResult result) {
        ExtentTestManager.createTest(result.getMethod().getMethodName());
    }
@Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().pass("Test Passed");
    }
@Override
    public void onTestFailure(ITestResult result) {
        String path = ScreenshotUtil.capture(DriverFactory.getDriver(), result.getMethod().getMethodName());
ExtentTestManager.getTest().fail(result.getThrowable());
        ExtentTestManager.getTest().addScreenCaptureFromPath(path);
    }
@Override
    public void onFinish(ITestContext context) {
        ExtentManager.getInstance().flush();
    }
}
