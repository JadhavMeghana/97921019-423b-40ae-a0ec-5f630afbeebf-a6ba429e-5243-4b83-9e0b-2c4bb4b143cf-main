package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.ReturnPolicyPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class ReturnPolicyPage {
     public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: ReturnPolicyPage
     * Author Name: Abhinav
     * Description: Constructor to initialize WebDriver and ExtentTest objects and create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */
    public ReturnPolicyPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }

    /**
     * Method Name: clickOnRefundPolicy
     * Author Name: Abhinav
     * Description: Clicks on the 'Refund Policy' element on the Return Policy page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnRefundPolicy() {
        try {
            helper.jsScrollToElement(ReturnPolicyPageLocator.refundPolicy);
            helper.clickOnElement(ReturnPolicyPageLocator.refundPolicy);
            LoggerHandling.info("Clicked on Refund Policy");
            test.log(Status.PASS, "Clicked on Refund Policy");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Refund Policy");
            test.log(Status.FAIL, "Not Clicked on Refund Policy");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_refundPolicy", test, "Not Clicked on Refund Policy");
        }
    }
}
