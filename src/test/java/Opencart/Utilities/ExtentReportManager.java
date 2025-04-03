package Opencart.Utilities;

import Opencart.Testcases.BaseClass;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ExtentReportManager implements ITestListener {
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;
    String repName;

    @Override
    public void onStart(ITestContext testContext) {
        // Generate a timestamp for the report
        String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timestamp + ".html";

        // Set up the ExtentSparkReporter with the correct path
        String reportPath = System.getProperty("user.dir") + File.separator + "Reports" + File.separator + repName;
        sparkReporter = new ExtentSparkReporter(reportPath);

        // Report configurations
        sparkReporter.config().setDocumentTitle("Opencart Automation Report");
        sparkReporter.config().setReportName("Opencart Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // Add system info to the report
        extent.setSystemInfo("Application", "Opencart");
        extent.setSystemInfo("Module", "Admin");
        extent.setSystemInfo("Sub Module", "Customers");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");

        // Fetch additional system info from test context parameters
        String os = testContext.getCurrentXmlTest().getParameter("os");
        if (os != null) {
            extent.setSystemInfo("Operating System", os);
        }

        String browser = testContext.getCurrentXmlTest().getParameter("browser");
        if (browser != null) {
            extent.setSystemInfo("Browser", browser);
        }

        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
        if (!includedGroups.isEmpty()) {
            extent.setSystemInfo("Groups", includedGroups.toString());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.PASS, result.getName() + " got successfully executed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // Create a test entry in the ExtentReport
        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.FAIL, result.getName() + " got failed");
        test.log(Status.INFO, result.getThrowable().getMessage());

        try {
            // Capture a screenshot on failure
            String imgPath = new BaseClass().captureScreen(result.getName());

            // Add the screenshot to the report
            test.addScreenCaptureFromPath(imgPath);
        } catch (IOException e) {
            // Log the exception if screenshot capturing fails
            test.log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }
    @Override
    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.SKIP, result.getName() + " got skipped");
        test.log(Status.INFO, result.getThrowable().getMessage());
    }

    @Override
    public void onFinish(ITestContext testContext) {
        extent.flush();

        String pathOfExtentReport = System.getProperty("user.dir") + File.separator + "Reports" + File.separator + repName;
        File extentReport = new File(pathOfExtentReport);

        try {
            Desktop.getDesktop().browse(extentReport.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}




                   /* [*
* try { URL url = new URL ("file:///"+System.getProperty("user.dir")+"\\Reports\\"+repName);
*
* // Create the email message
* ImageHtmlEmail email = new ImageHtmlEmail ();
* email.setDataSourceResolver (new DataSourceUrlResolver (url));
* email.setHostName("smtp.googlemail.com");
* email.setSmtpPort (465);
* email.setAuthenticator (new DefaultAuthenticator ("pavanoltraining@gmail.com", "password"));
* email.setSSLOnConnect (true);
* email.setFrom("pavanoltraining@gmail.com"); //Sender
* email.setSubject( "Test Results");
* email.setMsg("please find Attached Report....");
* email.addTo ("pavankumar.busyqa@gmail.com"); //Receiver
* email.attach(url, "extent report"
                                "please check report...");
* email.send(); // send the email
* }
* catch (Exception e) { e.printStackTrace(); */


