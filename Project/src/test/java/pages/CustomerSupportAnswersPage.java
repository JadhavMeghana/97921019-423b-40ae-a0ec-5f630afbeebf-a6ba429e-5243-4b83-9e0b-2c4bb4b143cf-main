package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.CustomerSupportAnswersPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class CustomerSupportAnswersPage {
    public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: CustomerSupportAnswersPage
     * Author Name: Abhinav
     * Description: Constructor to initialize WebDriver and ExtentTest objects and create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */
    public CustomerSupportAnswersPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }
    
    /**
     * Method Name: clickOnReturnPolicy
     * Author Name: Abhinav
     * Description: Clicks on the 'Return Policy' element on the Customer Support Answers page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnReturnPolicy() {
        try {
            
            helper.jsScrollToElement(CustomerSupportAnswersPageLocator.returnPolicy);
            helper.clickOnElement(CustomerSupportAnswersPageLocator.returnPolicy);
            LoggerHandling.info("Clicked on Return Policy");
            test.log(Status.PASS, "Clicked on Return Policy");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Return Policy");
            test.log(Status.FAIL, "Not Clicked on Return Policy");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_returnPolicy", test, "Not Clicked on Return Policy");
        }
    }
}
