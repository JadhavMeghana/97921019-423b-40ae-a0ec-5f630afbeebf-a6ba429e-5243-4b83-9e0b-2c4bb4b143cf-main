
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class InstallationServicesPage {
    public WebDriver driver;
    public ExtentTest test;
    public WebDriverHelper helper;
    public InstallationServicesPage(WebDriver driver,ExtentTest test){
        this.driver=driver;
        this.test=test;
        helper=new WebDriverHelper(driver, 10);
    }
    public void clickOnServicesCategory(By locator){
        try{
            helper.scrollByPixel(0,750);
            helper.clickOnElement(locator);
            LoggerHandling.info("Clicked on service category");
            test.log(Status.PASS,"Clicked on service category");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorClickServiceCategory",test,"Not Clicked on service category");
            LoggerHandling.error("Not Clicked on service category");
            test.log(Status.FAIL,"Not Clicked on service category");
        }
    }
}