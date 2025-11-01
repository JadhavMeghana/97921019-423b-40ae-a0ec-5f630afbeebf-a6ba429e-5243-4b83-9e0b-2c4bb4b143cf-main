package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.RefundPolicyPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class RefundPolicyPage {
    public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: RefundPolicyPage
     * Author Name: Abhinav
     * Description: Constructor to initialize WebDriver and ExtentTest objects and create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */
    public RefundPolicyPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }

    /**
     * Method Name: clickOnShippingAndDelivery
     * Author Name: Abhinav
     * Description: Clicks on the 'Shipping & Delivery' element on the Refund Policy page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnShippingAndDelivery() {
        try {
            helper.jsScrollToElement(RefundPolicyPageLocator.shippingAndDelivery);
            helper.clickOnElement(RefundPolicyPageLocator.shippingAndDelivery);
            LoggerHandling.info("Clicked on Shipping & Delivery");
            test.log(Status.PASS, "Clicked on Shipping & Delivery");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Shipping & Delivery");
            test.log(Status.FAIL, "Not Clicked on Shipping & Delivery");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_shippingAndDelivery", test, "Not Clicked on Shipping & Delivery");
        }
    }
}
