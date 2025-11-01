package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.KidsWorkshopPageLocators;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.Screenshot;
import utils.WebDriverHelper;

public class KidsWorkshpohPage {
    public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public KidsWorkshpohPage(WebDriver driver,ExtentTest test){
        this.test=test;
        this.driver=driver;
        helper=new WebDriverHelper(driver, 10);
    }
    
    /**
     * Method Name: clickOnRegisterNow
     * Description: Hovers over and clicks the "Register Now" button on the Kids Workshop page.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnRegisterNow(){
        try {
            helper.hoverOnElement(KidsWorkshopPageLocators.registerNow);
            helper.jsClick(KidsWorkshopPageLocators.registerNow);
            LoggerHandling.info("click on registerNow");
            test.log(Status.INFO, "click on registerNow");
        } catch (Exception e) {
            LoggerHandling.error("not click on registerNow");
            test.log(Status.FAIL, "not click on registerNow");
            ReportGenerator.attachScreenshotToReport("not click on registerNow", test, "not click on registerNow");
        }
    }
    /**
     * Method Name: clickOnFirstName
     * Description: Clicks on the "First Name" input field.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnFirstName(){
        try {
            helper.clickOnElement(KidsWorkshopPageLocators.firstName);
            LoggerHandling.info("click on first name");
            test.log(Status.INFO, "click on first name");
        } catch (Exception e) {
            LoggerHandling.error("not click on first name");
            test.log(Status.FAIL, "not click on first name");
            ReportGenerator.attachScreenshotToReport("not click on first name", test, "not click on first name");
        }
    }
    /**
     * Method Name: sendDataFirstName
     * Description: Sends the text "alphatest" to the "First Name" input field.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void sendDataFirstName(String value){
        try {
            helper.sendData(KidsWorkshopPageLocators.firstName, value);
            LoggerHandling.info("data send on firstName");
            test.log(Status.INFO, "data send on firstName");
        } catch (Exception e) {
            LoggerHandling.error("no data on firstName");
            test.log(Status.FAIL, "no data on firstName");
            ReportGenerator.attachScreenshotToReport("no data on firstName", test, "no data on firstName");
        }
    }
    
    /**
     * Method Name: clickOnLastName
     * Description: Clicks on the "Last Name" input field.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnLastName(){
        try {
            helper.clickOnElement(KidsWorkshopPageLocators.lastName);
            LoggerHandling.info("click on lastName");
            test.log(Status.INFO, "click on lastName");
        } catch (Exception e) {
            LoggerHandling.error("not click on lastName");
            test.log(Status.FAIL, "not click on lastName");
            ReportGenerator.attachScreenshotToReport("not click on lastName", test, "not click on lastName");
        }
    }
    /**
     * Method Name: sendDataLastName
     * Description: Sends the text "alphatest" to the "Last Name" input field.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void sendDataLastName(String value){
        try {
            helper.sendData(KidsWorkshopPageLocators.lastName, value);
            LoggerHandling.info("data send on lastName");
            test.log(Status.INFO, "data send on lastName");
        } catch (Exception e) {
            LoggerHandling.error("no data on lastName ");
            test.log(Status.FAIL, "no data on lastName");
            ReportGenerator.attachScreenshotToReport("no data on lastName", test, "no data on lastName");
        }
    }
    /**
     * Method Name: clickOnEmail
     * Description: Clicks on the "Email" input field.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnEmail(){
        try {
            helper.clickOnElement(KidsWorkshopPageLocators.email);
            LoggerHandling.info("click on email");
            test.log(Status.INFO, "click on email");
        } catch (Exception e) {
            LoggerHandling.error("not click on email");
            test.log(Status.FAIL, "not click on email");
            ReportGenerator.attachScreenshotToReport("not click on email", test, "not click on email");
        }
    }
    
    /**
     * Method Name: sendDataEmail
     * Description: Sends the email "test@gmail.com" to the "Email" input field.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void sendDataEmail(String value){
        try {
            helper.sendData(KidsWorkshopPageLocators.email, value);
            LoggerHandling.info("data send on email");
            test.log(Status.INFO, "data send on email");
        } catch (Exception e) {
            LoggerHandling.error("no data on email");
            test.log(Status.FAIL, "no data on email");
            ReportGenerator.attachScreenshotToReport("no data on email", test, "no data on email");
        }
    }
    /**
     * Method Name: clickOnWorkshop
     * Description: Clicks on the workshop selection dropdown or section.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnWorkshop(){
        try {
            helper.clickOnElement(KidsWorkshopPageLocators.workshop);
            LoggerHandling.info("click on workshop");
            test.log(Status.INFO, "click on workshop");
        } catch (Exception e) {
            LoggerHandling.error("not click on workshop");
            test.log(Status.FAIL, "not click on workshop");
            ReportGenerator.attachScreenshotToReport("not click on workshop", test, "not click on workshop");
        }
    }
    
    /**
     * Method Name: clickOnSpaceOdessey
     * Description: Selects the "Space Odyssey" workshop option.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnSpaceOdessey(){
        try {
            helper.clickOnElement(KidsWorkshopPageLocators.spaceOdessey);
            LoggerHandling.info("click on spaceOdessey");
            test.log(Status.INFO, "click on spaceOdessey");
        } catch (Exception e) {
            LoggerHandling.error("not click on spaceOdessey");
            test.log(Status.FAIL, "not click on spaceOdessey");
            ReportGenerator.attachScreenshotToReport("not click on spaceOdessey", test, "not click on spaceOdessey");
        }
    }
    
    /**
     * Method Name: clickOnHowFound
     * Description: Clicks on the "How did you find us?" dropdown or section.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnHowFound(){
        try {
            helper.clickOnElement(KidsWorkshopPageLocators.howFound);
            LoggerHandling.info("click on howFound");
            test.log(Status.INFO, "click on howFound");
        } catch (Exception e) {
            LoggerHandling.error("not click on howFound");
            test.log(Status.FAIL, "not click on howFound");
            ReportGenerator.attachScreenshotToReport("not click on howFound", test, "not click on howFound");
        }
    }
    
    /**
     * Method Name: clickOnFriendsAndFamily
     * Description: Selects the "Friends and Family" option from the "How did you find us?" section.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnFriendsAndFamily(){
        try {
            helper.clickOnElement(KidsWorkshopPageLocators.friendsAndFamily);
            LoggerHandling.info("click on friendsAndFamily");
            test.log(Status.INFO, "click on friendsAndFamily");
        } catch (Exception e) {
            LoggerHandling.error("not click on friendsAndFamily");
            test.log(Status.FAIL, "not click on friendsAndFamily");
            ReportGenerator.attachScreenshotToReport("not click on friendsAndFamily", test, "not click on friendsAndFamily");
        }
    }
    
    /**
     * Method Name: clickOnResisterButton
     * Description: Clicks on the final "Register" button to submit the form.
     *              Takes a screenshot after clicking and logs the result.
     *              Attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnResisterButton(){
        try {
            helper.clickOnElement(KidsWorkshopPageLocators.registerButton);
            Screenshot.captureScreenShot("Register Button");
            LoggerHandling.info("click on registerButton");
            test.log(Status.INFO, "click on registerButton");
        } catch (Exception e) {
            LoggerHandling.error("not click on registerButton");
            test.log(Status.FAIL, "not click on registerButton");
            ReportGenerator.attachScreenshotToReport("not click on registerButton", test, "not click on registerButton");
        }
    }
}
