package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.CreditCenterPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class CreditCenterPage {
    public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: CreditCenterPage
     * Author Name: Abhinav
     * Description: Constructor to initialize WebDriver and ExtentTest objects and create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */
    public CreditCenterPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }


    /**
     * Method Name: clickOnOrderCancellation
     * Author Name: Abhinav
     * Description: Clicks on the 'Order Cancellation' element on the Credit Center page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnOrderCancellation() {
        try {
            helper.jsScrollToElement(CreditCenterPageLocator.orderCancellation);
            helper.clickOnElement(CreditCenterPageLocator.orderCancellation);
            LoggerHandling.info("Clicked on Order Cancellation");
            test.log(Status.PASS, "Clicked on Order Cancellation");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Order Cancellation");
            test.log(Status.FAIL, "Not Clicked on Order Cancellation");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_orderCancellation", test, "Not Clicked on Order Cancellation");
        }
    }
    
    /**
     * Method Name: verifyText
     * Author Name: Abhinav
     * Description: Verifies that the specified text element on the Credit Center page matches the expected value and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void verifyText(String label) {
        try {
            helper.assertText(CreditCenterPageLocator.text, label);
            LoggerHandling.info("Verified Text "+label);
            test.log(Status.PASS, "Verified Text "+label);
        } catch (Exception e) {
            LoggerHandling.error("Not Verified Text");
            test.log(Status.FAIL, "Not Verified Text");
            ReportGenerator.attachScreenshotToReport("error_in_verifying_text", test, "Not Verified Text");
        }
    }
    
    
    /**
     * Method Name: clickOnApplyNow
     * Author Name: Abhinav
     * Description: Clicks on the 'Apply Now' element on the Credit Center page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnApplyNow() {
        try {
            helper.scrollByPixel(0, 1250);
            helper.clickOnElement(CreditCenterPageLocator.applyNow);
            LoggerHandling.info("Clicked on Apply Now");
            test.log(Status.PASS, "Clicked on Apply Now");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Apply Now");
            test.log(Status.FAIL, "Not Clicked on Apply Now");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_applyNow", test, "Not Clicked on Apply Now");
        }
    }
}
