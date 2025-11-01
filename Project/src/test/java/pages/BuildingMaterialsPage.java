package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class BuildingMaterialsPage {
    public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: HomeDepotHomePage
     * Author Name: Krishna
     * Description: Constructor to initialize WebDriver and ExtentTest objects and create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */
 
    public BuildingMaterialsPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }

     /**
     * Method Name: clickOnLink
     * Author Name: Krishna
     * Description: Clicks on the "Link" element on the Building Materials Page
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnLink(By locator){
        try {
            helper.clickOnElement(locator);
            test.log(Status.PASS, "clicked on element");
            LoggerHandling.info("clicked on element");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            test.log(Status.FAIL, "unable to click on building materials");
            LoggerHandling.error("unable to click on building materials");
        }
    }

    /**
     * Method Name: verifyUrl
     * Author Name: Krishna
     * Description: Verifies that the current URL contains the expected path segment and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void verifyUrlContaining(String url) {
        try {
            helper.verifyUrlContains(url);
            LoggerHandling.info("Verified Url "+ url);
            test.log(Status.PASS, "Verified Url " + url);
        } catch (Exception e) {
            LoggerHandling.error("Not Verified Url");
            test.log(Status.FAIL, "Not Verified Url");
            ReportGenerator.attachScreenshotToReport("error_in_verifying_url", test, "Not Verified Url");
        }
    }
}
