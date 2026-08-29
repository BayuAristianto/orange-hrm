package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportManager {

    // TODO:
    // 1. Create ExtentReports
    // 2. Create ThreadLocal<ExtentTest>
    // 3. Provide createTest()
    // 4. Provide getTest()
    // 5. Provide flush()
    private static final ExtentReports EXTENT;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    static {
        ExtentSparkReporter reporter =
                new ExtentSparkReporter("test-output/extent-report.html");
        EXTENT = new ExtentReports();
        EXTENT.attachReporter(reporter);

    }
    public static void createTest(String testName) {
        TEST.set(EXTENT.createTest(testName));
    }

    public static ExtentTest getTest() {
        return TEST.get();
    }

    public static void flush() {
        EXTENT.flush();
        TEST.remove();
    }
}
