
package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.BathroomServicesPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class BathroomServicesPage {
    public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public BathroomServicesPage(WebDriver driver,ExtentTest test){
        this.driver=driver;
        this.test=test;
        helper=new WebDriverHelper(driver, 10);
    }
    /*
     * Method Name: verifyBathroomInstallationServices
     * Author Name: Shalini Behera
     * Description: This method is used to verify Bathroom Installation Services
     * Parameters: NA
     * Return Type: void
     */
    public void verifyBathroomInstallationServices(String value){
        try{
            helper.assertText(BathroomServicesPageLocator.bathroomInstallationServices, value);
            helper.navigateToPreviousPage();
            LoggerHandling.info("Verified Bathroom Installation Services Label");
            test.log(Status.PASS,"Verified Bathroom Installation Services Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifyBathroomInstallation",test,"errorVerifyBathroomInstallation");
            LoggerHandling.error("Not verified Bathroom Installation Services Label");
            test.log(Status.FAIL,"Not verified Bathroom Installation Services Label");
        }
    }
}
