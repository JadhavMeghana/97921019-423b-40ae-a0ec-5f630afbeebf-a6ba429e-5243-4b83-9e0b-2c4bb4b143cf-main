package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.WrenchPageLocators;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class WrenchPage {
    public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public WrenchPage(WebDriver driver,ExtentTest test){
        this.test=test;
        this.driver=driver;
        helper=new WebDriverHelper(driver, 30);
    }
    /**
     * Method Name: clickOnCategory
     * Description: Clicks on the "Category" section on the Wrench page.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnCategory(){
        try {
            helper.scrollByPixel(0,800);
            helper.waitForElementVisible(WrenchPageLocators.category);
            helper.clickOnElement(WrenchPageLocators.category);
            LoggerHandling.info("click on category");
            test.log(Status.INFO, "click on category");
        } catch (Exception e) {
            LoggerHandling.error("not click on category");
            test.log(Status.FAIL, "not click on category");
            ReportGenerator.attachScreenshotToReport("not click on category", test, "not click on category");
        }
    }
    
    /**
     * Method Name: clickOnWrenchType
     * Description: Clicks on the type of wrench in category based on the locator.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnWrenchType(By locator){
        try {
            helper.clickOnElement(locator);
            LoggerHandling.info("click on wrench type");
            test.log(Status.INFO, "click on wrench type");
        } catch (Exception e) {
            LoggerHandling.error("not click on wrench type");
            test.log(Status.FAIL, "not click on wrench type");
            ReportGenerator.attachScreenshotToReport("not click on wrench type", test, "not click on wrench type");
        }
    }
}
