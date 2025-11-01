package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.ProductRecallsPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class ProductRecallsPage {
    public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: ProductRecallsPage
     * Author Name: Abhinav
     * Description: Constructor to initialize WebDriver and ExtentTest objects and create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */
    public ProductRecallsPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }

    /**
     * Method Name: clickOnMyPreferenceCenter
     * Author Name: Abhinav
     * Description: Clicks on the 'My Preference Center' element on the Product Recalls page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnMyPreferenceCenter() {
        try {
            helper.jsScrollToElement(ProductRecallsPageLocator.myPreferenceCenter);
            helper.clickOnElement(ProductRecallsPageLocator.myPreferenceCenter);
            LoggerHandling.info("Clicked on My Preference Center");
            test.log(Status.PASS, "Clicked on My Preference Center");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on My Preference Center");
            test.log(Status.FAIL, "Not Clicked on My Preference Center");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_myPreferenceCenter", test, "Not Clicked on My Preference Center");
        }
    }
}
