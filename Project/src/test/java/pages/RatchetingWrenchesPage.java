package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.RatchetingWrenchesPageLocators;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class RatchetingWrenchesPage {
    public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public RatchetingWrenchesPage(WebDriver driver,ExtentTest test){
        this.test=test;
        this.driver=driver;
        helper=new WebDriverHelper(driver, 10);
    }
    
    /**
     * Method Name: verifyRatchetingWrenchLabel
     * Description: Verifies the presence of the "Ratcheting Wrenches" label on the page.
     *              Navigates back to the previous pages after verification.
     *              Logs the result and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void verifyRatchetingWrenchLabel(String label){
        try {
            helper.assertText(RatchetingWrenchesPageLocators.RatchetingWrenchesLabel, label);
            helper.navigateToPreviousPage();
            helper.navigateToPreviousPage();
            LoggerHandling.info("verified the Ratcheting Wrenches");
            test.log(Status.INFO, "verified Ratcheting Wrenches");
        } catch (Exception e) {
            LoggerHandling.error("not verified the Ratcheting Wrenches");
            test.log(Status.FAIL, "not verified the Ratcheting Wrenches");
            ReportGenerator.attachScreenshotToReport("not verified the Ratcheting Wrenches", test, "not verified the Ratcheting Wrenches");
        }
    }
}
