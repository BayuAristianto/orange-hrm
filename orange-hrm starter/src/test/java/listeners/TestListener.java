package listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ReportManager;
import utils.ScreenshotUtil;
import tests.LoginTest;

public class TestListener implements ITestListener {
    private static final Logger log =
            LogManager.getLogger(TestListener.class);
    @Override
    public void onTestStart(ITestResult result) {
        // TODO: Log/print test name
        String testName = result.getMethod().getMethodName();

        ReportManager.createTest(testName);

        log.info("Test Started: {}", testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // TODO: Log/print PASS
        ReportManager.getTest().pass("Test Passed");

        log.info("Test Passed: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // TODO:
        // 1. Get WebDriver from test instance
        // 2. Capture screenshot
        // 3. Save with test name + timestamp
        // 4. Log failure
        ReportManager.getTest().fail(result.getThrowable());

        log.error("Test Failed: {}", result.getMethod()
                .getMethodName(), result.getThrowable()
        );

        String testName = result.getMethod().getMethodName();

        LoginTest test = (LoginTest) result.getInstance();

        WebDriver driver = test.getDriver();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e)
        {
            e.printStackTrace();
        }
        String screenshotPath = ScreenshotUtil.capture(
                driver, testName
                );

        ReportManager.getTest()
                .fail(result.getThrowable());

        ReportManager.getTest()
                .addScreenCaptureFromPath(
                        screenshotPath
                );
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // TODO: Log/print SKIPPED
        ReportManager.getTest().skip("SKIPPER");
        log.warn("SKIPPED: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("=== ALL SUITE EXECUTION DONE: {} ===", context.getName());
        ReportManager.flush();
    }


}
