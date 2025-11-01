package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.google.common.io.Files;

public class ReportGenerator extends Base {

    public static TakesScreenshot ts;

    public static ExtentReports createReports(String fileName) {
        ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/" + fileName + ".html");
        ExtentReports reports = new ExtentReports();
        reports.attachReporter(spark);
        return reports;
    }

    public static String captureScreenshot(String fileName) {
        String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String name = fileName + timestamp + ".png";
        String dest = "./" + name;
        ts = (TakesScreenshot) driver;
        File file = ts.getScreenshotAs(OutputType.FILE);
        File ssDir = new File(System.getProperty("user.dir") + "/reports");

        if (!ssDir.exists()) {
            ssDir.mkdirs();
        }
        File target = new File(ssDir, name);
        try {
            Files.copy(file, target);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return dest;
    }

    public static void attachScreenshotToReport(String fileName, ExtentTest test, String description) {
        try {
            test.log(Status.INFO, description, MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot(fileName)).build());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
