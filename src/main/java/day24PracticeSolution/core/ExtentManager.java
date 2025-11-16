package day24PracticeSolution.core;



import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Paths;

public class ExtentManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentTest createTest(String name) {
        if (extent == null) {
            String out = Paths.get("reports","ExtentReport.html").toString();
            ExtentSparkReporter spark = new ExtentSparkReporter(out);
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        ExtentTest t = extent.createTest(name);
        test.set(t);
        return t;
    }

    public static ExtentTest getTest() { return test.get(); }
    public static void flush() { if (extent != null) extent.flush(); }
}

