package com.hrm.utilities;

import java.io.File;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
//package com.hrm.utilities.ExtentListenerClassHRM
public class ExtentListenerClassHRM implements ITestListener {

    ExtentSparkReporter htmlReporter;
    ExtentReports reports;
    ExtentTest test;

    public void ConfigureReport() {
        readconfighrm readConfig = new readconfighrm();

        htmlReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "//Reports//report.html");
        reports = new ExtentReports();
        reports.attachReporter(htmlReporter);

        reports.setSystemInfo("Machine", "testpc1");
        reports.setSystemInfo("OS", "Windows11");
        reports.setSystemInfo("Browser", readConfig.getbrowser());
        reports.setSystemInfo("Username", "Nitish");

        htmlReporter.config().setDocumentTitle("Extent Demo");
        htmlReporter.config().setReportName("First Report");
        htmlReporter.config().setTheme(Theme.DARK);
    }

    @Override
    public void onStart(ITestContext context) {
        ConfigureReport();
        System.out.println("On Start Method Invoked");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("On Finish Method Invoked");
        reports.flush();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Name of Test Failed: " + result.getName());
        test = reports.createTest(result.getName());

        String screenShotPath = System.getProperty("user.dir") + "\\ScreenShot\\" + result.getName() + ".png";
        File screenShotFile = new File(screenShotPath);

        if (screenShotFile.exists()) {
            try {
                test.fail("Captured Screenshot: ").addScreenCaptureFromPath(screenShotPath);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Skipped: " + result.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Method started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Success: " + result.getName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not implemented
    }
}
