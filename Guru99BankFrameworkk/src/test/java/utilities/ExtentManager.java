package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if(extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            "reports/ExtentReport.html");

            spark.config()
                    .setDocumentTitle(
                            "Guru99 Automation Report");

            spark.config()
                    .setReportName(
                            "Regression Suite");

            extent =
                    new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo(
                    "Framework",
                    "Selenium TestNG");

            extent.setSystemInfo(
                    "Browser",
                    "Chrome");

            extent.setSystemInfo(
                    "Tester",
                    "Aditya");
        }

        return extent;
    }
}