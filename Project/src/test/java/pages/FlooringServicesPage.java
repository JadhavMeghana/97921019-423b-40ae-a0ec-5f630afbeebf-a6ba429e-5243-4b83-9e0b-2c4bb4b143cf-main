
package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.FlooringServicesPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class FlooringServicesPage {
    public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public FlooringServicesPage(WebDriver driver,ExtentTest test){
        this.driver=driver;
        this.test=test;
        helper=new WebDriverHelper(driver, 10);
    }
    /*
     * Method Name: verifyFlooringInstallation
     * Author Name: Shalini Behera
     * Description: This method is used to verify Flooring Installation
     * Parameters: NA
     * Return Type: void
     */
    public void verifyFlooringInstallation(String value){
        try{
            helper.assertText(FlooringServicesPageLocator.flooringInstallation, value);
            helper.navigateToPreviousPage();
            LoggerHandling.info("Verified Flooring Installation Label");
            test.log(Status.PASS,"Verified Flooring Installation Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifyFlooringInstallation",test,"errorVerifyFlooringInstallation");
            LoggerHandling.error("Not verified Flooring Installation Label");
            test.log(Status.FAIL,"Not verified Flooring Installation Label");
        }
    }
}
