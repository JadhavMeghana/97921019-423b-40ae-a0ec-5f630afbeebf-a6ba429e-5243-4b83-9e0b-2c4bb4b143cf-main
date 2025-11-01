
package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.AppliancesPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class AppliancesPage {
     public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public AppliancesPage(WebDriver driver,ExtentTest test){
        this.driver=driver;
        this.test=test;
        helper=new WebDriverHelper(driver, 10);
    }
    /*
     * Method Name: verifyAppliances
     * Author Name: Shalini Behera
     * Description: This method is used to verify APPLIANCES label
     * Parameters: NA
     * Return Type: void
     */
    public void verifyAppliances(String value){
        try{
            helper.assertText(AppliancesPageLocator.appliancesLabel,value);
            LoggerHandling.info("Verified APPLIANCES Label");
            test.log(Status.PASS,"Verified APPLIANCES Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifyAppliances",test,"errorVerifyAppliances");
            LoggerHandling.error("Not verified APPLIANCES Label");
            test.log(Status.FAIL,"Not verified APPLIANCES Label");
        }
    }
    /*
     * Method Name: clickOnKitchenAppliances
     * Author Name: Shalini Behera
     * Description: This method is used to click Kitchen Appliances Packages
     * Parameters: NA
     * Return Type: void
     */
    public void clickOnKitchenAppliances(){
        try{
            helper.clickOnElement(AppliancesPageLocator.kitchenAppliance);
            LoggerHandling.info("Clicked on Kitchen Appliance Packages");
            test.log(Status.PASS,"Clicked on Kitchen Appliance Packages");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorClickKitchenAppliance",test,"errorClickKitchenAppliance");
            LoggerHandling.error("Not clicked on Kitchen Appliance Packages");
            test.log(Status.FAIL,"Not clicked on Kitchen Appliance Packages");
        }
    }
    /*
     * Method Name: verifyKitchenAppliances
     * Author Name: Shalini Behera
     * Description: This method is used to verify KITCHEN APPLIANCE PACKAGES
     * Parameters: NA
     * Return Type: void
     */
    public void verifyKitchenAppliances(String value){
        try{
            helper.assertText(AppliancesPageLocator.kitchenApplianceLabel,value);
            LoggerHandling.info("Verified KITCHEN APPLIANCE PACKAGES Label");
            test.log(Status.PASS,"Verified KITCHEN APPLIANCE PACKAGES Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifyKITCHENAPPLIANCEPACKAGES",test,"errorVerifyKITCHENAPPLIANCEPACKAGES");
            LoggerHandling.error("Not verified KITCHEN APPLIANCE PACKAGES Label");
            test.log(Status.FAIL,"Not verified KITCHEN APPLIANCE PACKAGES Label");
        }
    }
    
}
