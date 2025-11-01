package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.WrenchSetsPageLocators;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class WrenchSetPage {
    public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public WrenchSetPage(WebDriver driver,ExtentTest test){
        this.test=test;
        this.driver=driver;
        helper=new WebDriverHelper(driver, 10);
    }
    
    /**
     * Method Name: verifyWrenchSetLabel
     * Description: Verifies the presence of the respective labels on the page.
     *              Logs the result and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void verifyWrenchSetLabel(String label){
        try {
            helper.assertText(WrenchSetsPageLocators.wrenchSetsLabel, label);
            LoggerHandling.info("verified the Wrench Sets");
            test.log(Status.INFO, "verified Wrench Sets");
        } catch (Exception e) {
            LoggerHandling.error("not verified the Wrench Sets");
            test.log(Status.FAIL, "not verified the Wrench Sets");
            ReportGenerator.attachScreenshotToReport("not verified the Wrench Sets", test, "not verified the Wrench Sets");
        }
    }
}
