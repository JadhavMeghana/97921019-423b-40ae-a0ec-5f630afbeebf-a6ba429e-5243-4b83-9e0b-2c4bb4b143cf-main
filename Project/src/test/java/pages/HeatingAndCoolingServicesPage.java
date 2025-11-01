
package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.HeatingAndCoolingServicesPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.Screenshot;
import utils.WebDriverHelper;

public class HeatingAndCoolingServicesPage {
   public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public HeatingAndCoolingServicesPage(WebDriver driver,ExtentTest test){
        this.driver=driver;
        this.test=test;
        helper=new WebDriverHelper(driver, 10);
    }
    /*
     * Method Name: verifyHVACServices
     * Author Name: Shalini Behera
     * Description: This method is used to verify HVAC Services
     * Parameters: NA
     * Return Type: void
     */
    public void verifyHVACServices(String label){
        try{
            helper.assertText(HeatingAndCoolingServicesPageLocator.hvacServices,label);
            helper.navigateToPreviousPage();
            Screenshot.captureScreenShot("HomePage");
            ReportGenerator.attachScreenshotToReport("HomePage", test, "HomePage");
            LoggerHandling.info("Verified HVAC Services Label");
            test.log(Status.PASS,"Verified HVAC Services Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifyHVACServices",test,"errorVerifyHVACServices");
            LoggerHandling.error("Not verified HVAC Services Label");
            test.log(Status.FAIL,"Not verified HVAC Services Label");
        }
    }
}
