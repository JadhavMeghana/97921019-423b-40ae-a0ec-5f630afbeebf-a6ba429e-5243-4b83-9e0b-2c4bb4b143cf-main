package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.WrenchPageLocators;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class AdjustableWrenchPage {
     public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public AdjustableWrenchPage(WebDriver driver,ExtentTest test){
        this.test=test;
        this.driver=driver;
        helper=new WebDriverHelper(driver, 10);
    }
    
    /**
     * Method Name: verifyAdjustableWrenchLabel
     * Description: Verifies the presence of the "Adjustable Wrenches" label on the page,
     *              then navigates back to the previous pages. Logs the result and attaches
     *              a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void verifyAdjustableWrenchLabel(String label){
        try {
            helper.assertText(WrenchPageLocators.adjustableWrenches, label);
            helper.navigateToPreviousPage();
            // helper.navigateToPreviousPage();
            LoggerHandling.info("verified the Adjustable Wrenches");
            test.log(Status.INFO, "verified Adjustable Wrenches");
        } catch (Exception e) {
            LoggerHandling.error("not verified the Adjustable Wrenches");
            test.log(Status.FAIL, "not verified the Adjustable Wrenches");
            ReportGenerator.attachScreenshotToReport("not verified the Adjustable Wrenches", test, "not verified the Adjustable Wrenches");
        }
    }
}
