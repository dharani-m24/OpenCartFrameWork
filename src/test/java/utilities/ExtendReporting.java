package utilities;

import baseClass.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtendReporting implements ITestListener {

    ExtentSparkReporter sparkReporter; //UI of the report
    ExtentReports extent;// populating common information of the report
    ExtentTest test;//creating testcase entires in the report and update status of the report
    String repName;

    public void onStart(ITestContext context) {

        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); // time stamp
        repName = "Test-Report-" + timeStamp + ".html";
        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName); // specify location of the report

        sparkReporter.config().setDocumentTitle("opencart Automation Report"); // Title of report
        sparkReporter.config().setReportName("opencart Functional Testing"); // name of the report
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application", "opencart");
        extent.setSystemInfo("Module", "Admin");
        extent.setSystemInfo("Sub Module", "Customers");

        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");

        /*String os = context.getCurrentXmlTest().getParameter("os");
        extent.setSystemInfo("Operating System", os);*/

        String browser = context.getCurrentXmlTest().getParameter("browser");
        extent.setSystemInfo("Browser", browser);

        /*List<String> includedGroups = context.getCurrentXmlTest().getIncludedGroups();
        if (!includedGroups.isEmpty()) {
            extent.setSystemInfo("Groups", includedGroups.toString());
        }*/

    }


    public void onTestStart(ITestResult result) {

        System.out.println("test started");
    }

    public void onTestSuccess(ITestResult result) {
        test=extent.createTest(result.getTestClass().getName()); //create a new entry in the report
        test.log(Status.PASS,"Testcase passed is "+result.getName()); //update the status
    }

    public void onTestFailure(ITestResult result) {

        test=extent.createTest(result.getTestClass().getName()); //create a new entry in the report
        test.log(Status.FAIL,"Testcase failed is"+result.getName());
        test.log(Status.INFO,"Test case failed is"+result.getThrowable());

        try {
            String imgPath = new BaseClass().captureScreen(result.getName());

            System.out.println("Imagepath"+imgPath);
            test.addScreenCaptureFromPath(imgPath);
        }
        catch (IOException e1) {
            e1.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result) {

        test=extent.createTest(result.getName()); //create a new entry in the report
        test.log(Status.SKIP,"Testcase failed is"+result.getName());
    }


    public void onFinish(ITestContext context) {

        extent.flush();
    }

}
