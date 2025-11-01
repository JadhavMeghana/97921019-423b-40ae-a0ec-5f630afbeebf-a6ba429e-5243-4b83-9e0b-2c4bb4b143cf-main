
package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.BathroomServicesPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class DoorsAndWindowsServicesPage {
    public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public DoorsAndWindowsServicesPage(WebDriver driver,ExtentTest test){
        this.driver=driver;
        this.test=test;
        helper=new WebDriverHelper(driver, 10);
    }
    /*
     * Method Name: verifyWindowDoorServices
     * Author Name: Shalini Behera
     * Description: This method is used to verify Window & Door Services
     * Parameters: NA
     * Return Type: void
     */
    public void verifyWindowDoorServices(String value){
        try{
            helper.assertText(BathroomServicesPageLocator.bathroomInstallationServices,value);
            helper.navigateToPreviousPage();
            LoggerHandling.info("Verified Window & Door Services Label");
            test.log(Status.PASS,"Verified Window & Door Services Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifyWindow&DoorServices",test,"errorVerifyWindow&DoorServices");
            LoggerHandling.error("Not verified Window & Door Services Label");
            test.log(Status.FAIL,"Not verified Window & Door Services Label");
        }
    }
}
