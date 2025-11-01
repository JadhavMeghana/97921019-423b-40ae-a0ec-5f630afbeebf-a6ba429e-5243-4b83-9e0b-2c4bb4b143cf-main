package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.AboutYourOnlineOrderPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class AboutYourOnlineOrderPage {
    public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: AboutYourOnlineOrderPage
     * Author Name: Abhinav
     * Description: Constructor to initialize WebDriver and ExtentTest objects and create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */
    public AboutYourOnlineOrderPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }

    /**
     * Method Name: clickOnProductRecalls
     * Author Name: Abhinav
     * Description: Clicks on the 'Product Recalls' element and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnProductRecalls() {
        try {
            helper.jsScrollToElement(AboutYourOnlineOrderPageLocator.productRecalls);
            helper.clickOnElement(AboutYourOnlineOrderPageLocator.productRecalls);
            LoggerHandling.info("Clicked on Product Recalls");
            test.log(Status.PASS, "Clicked on Product Recalls");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Product Recalls");
            test.log(Status.FAIL, "Not Clicked on Product Recalls");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_productRecalls", test, "Not Clicked on Product Recalls");
        }
    }
}
