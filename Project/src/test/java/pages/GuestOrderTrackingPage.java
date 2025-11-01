package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.GuestOrderTrackingPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class GuestOrderTrackingPage {
    public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: GuestOrderTrackingPage
     * Author Name: Abhinav
     * Description: Constructor to initialize WebDriver and ExtentTest objects and create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */
    public GuestOrderTrackingPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }

    /**
     * Method Name: clickOnPayYourCreditCard
     * Author Name: Abhinav
     * Description: Clicks on the 'Pay Your Credit Card' element on the Guest Order Tracking page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnPayYourCreditCard() {
        try {
            helper.jsScrollToElement(GuestOrderTrackingPageLocator.payYourCreditCard);
            helper.clickOnElement(GuestOrderTrackingPageLocator.payYourCreditCard);
            LoggerHandling.info("Clicked on Pay Your Credit Card");
            test.log(Status.PASS, "Clicked on Pay Your Credit Card");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Pay Your Credit Card");
            test.log(Status.FAIL, "Not Clicked on Pay Your Credit Card");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_payYourCreditCard", test, "Not Clicked on Pay Your Credit Card");
        }
    }
}
