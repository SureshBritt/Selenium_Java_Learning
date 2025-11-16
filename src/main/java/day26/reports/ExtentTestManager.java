package day26.reports;

import com.aventstack.extentreports.*;
public class ExtentTestManager {
private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
public static ExtentTest createTest(String testName) {
        ExtentTest t = ExtentManager.getInstance().createTest(testName);
        test.set(t);
        return t;
    }
public static ExtentTest getTest() {
        return test.get();
    }
}
