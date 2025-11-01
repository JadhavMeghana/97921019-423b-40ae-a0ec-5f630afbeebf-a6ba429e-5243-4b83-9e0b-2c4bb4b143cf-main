
package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.SavingsCenterPageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class SavingsCenterPage {
    public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public SavingsCenterPage(WebDriver driver,ExtentTest test){
        this.driver=driver;
        this.test=test;
        helper=new WebDriverHelper(driver, 10);
    }
    /*
     * Method Name: verifySavingCenter
     * Author Name: Shalini Behera
     * Description: This method is used to verify SAVINGS CENTER
     * Parameters: NA
     * Return Type: void
     */
    public void verifySavingCenter(String label){
        try{
            helper.assertText(SavingsCenterPageLocator.savingsCenter,label);
            LoggerHandling.info("Verified SAVINGS CENTER Label");
            test.log(Status.PASS,"Verified SAVINGS CENTER Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifySAVINGSCENTER",test,"errorVerifySAVINGSCENTER");
            LoggerHandling.error("Not verified SAVINGS CENTER Label");
            test.log(Status.FAIL,"Not verified SAVINGS CENTER Label");
        }
    }
    public void navigateBackToHomePage(){
        try{
            helper.navigateToPreviousPage();
            LoggerHandling.info("Navigated back to home page");
            test.log(Status.PASS,"Navigated back to home page");
        }catch(Exception e){
            LoggerHandling.error("Could not navigate back to home page");
            test.log(Status.FAIL,"Could not navigate back to home page");

        }
    }
}
