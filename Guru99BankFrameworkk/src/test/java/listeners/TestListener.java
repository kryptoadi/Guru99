package listeners;

import org.testng.*;

import com.aventstack.extentreports.*;

import base.BaseTest;
import utilities.*;

public class TestListener
        implements ITestListener {

    ExtentReports extent =
            ExtentManager.getInstance();

    ExtentTest test;

    @Override
    public void onTestStart(
            ITestResult result) {

        test =
                extent.createTest(
                        result.getName());
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        try {

            String path =
                    ScreenshotUtil
                    .captureScreenshot(
                            BaseTest.driver,
                            result.getName());

            test.pass("Test Passed");

            if(path != null) {

                test.addScreenCaptureFromPath(
                        path);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        try {

            String path =
                    ScreenshotUtil
                    .captureScreenshot(
                            BaseTest.driver,
                            result.getName());

            test.fail(
                    result.getThrowable());

            if(path != null) {

                test.addScreenCaptureFromPath(
                        path);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(
            ITestContext context) {

        extent.flush();
    }
}