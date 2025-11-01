package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.ImpactWrenchPageLocators;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class ImpactWrenchPage {
    public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public ImpactWrenchPage(WebDriver driver,ExtentTest test){
        this.test=test;
        this.driver=driver;
        helper=new WebDriverHelper(driver, 10);
    }
    /**
     * Method Name: verifyImpactWrenchLabel
     * Description: Verifies the presence of the "Impact Wrenches" label on the page.
     *              Navigates back to the previous page after verification.
     *              Logs the result and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void verifyImpactWrenchLabel(String label){
        try {
            helper.assertText(ImpactWrenchPageLocators.impactWrenchLabel, label);
            helper.navigateToPreviousPage();
            LoggerHandling.info("verified the impactWrenchLabel");
            test.log(Status.INFO, "verified impactWrenchLabel");
        } catch (Exception e) {
            LoggerHandling.error("not verified the impactWrenchLabel");
            test.log(Status.FAIL, "not verified the impactWrenchLabel");
            ReportGenerator.attachScreenshotToReport("not verified the impactWrenchLabel", test, "not verified the impactWrenchLabel");
        }
    }
}
