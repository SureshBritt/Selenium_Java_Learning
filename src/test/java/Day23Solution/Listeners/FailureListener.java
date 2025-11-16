package Day23Solution.Listeners;



import Day23Solution.base.BaseTest;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class FailureListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        Object inst = result.getInstance();
        if (inst instanceof BaseTest) {
            ((BaseTest) inst).takePng(); // Allure @Attachment
        }
    }
}

