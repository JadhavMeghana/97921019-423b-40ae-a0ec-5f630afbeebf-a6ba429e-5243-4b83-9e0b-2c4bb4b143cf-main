package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.MyPreferenceCenterPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class MyPreferenceCenterPage {
    public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: MyPreferenceCenterPage
     * Author Name: Abhinav
     * Description: Constructor to initialize WebDriver and ExtentTest objects and create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */
    public MyPreferenceCenterPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }

    /**
     * Method Name: clickOnPrivacyAndSecurityCenter
     * Author Name: Abhinav
     * Description: Clicks on the 'Privacy and Security Center' element on the My Preference Center page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnPrivacyAndSecurityCenter() {
        try {
            helper.jsScrollToElement(MyPreferenceCenterPageLocator.privacyAndSecurityCenter);
            helper.clickOnElement(MyPreferenceCenterPageLocator.privacyAndSecurityCenter);
            LoggerHandling.info("Clicked on Privacy And Security Center");
            test.log(Status.PASS, "Clicked on Privacy And Security Center");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Privacy And Security Center");
            test.log(Status.FAIL, "Not Clicked on Privacy And Security Center");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_privacyAndSecurityCenter", test, "Not Clicked on Privacy And Security Center");
        }
    }
}
