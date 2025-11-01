package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.BuildingMaterialsPageLocator;
import uistore.HomeDepotHomePageLocator;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class HomeDepotHomePage {
    public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: HomeDepotHomePage
     * Author Name: Abhinav
     * Description: Constructor to initialize WebDriver and ExtentTest objects and
     * create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */

    public HomeDepotHomePage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }

    /**
     * Method Name: clickOnFooterElement
     * Author Name: Jadav Meghana
     * Description: Scrolls to and clicks on the element belonging to footer
     * Logs the result and captures a screenshot if the click action fails.
     * Return Type: void
     * Parameter List: None
     */

    public void clickOnFooterElement(By locator) {
        try {
            helper.jsScrollToElement(locator);
            helper.clickOnElement(locator);
            LoggerHandling.info("Clicked on Check Special Offers");
            test.log(Status.PASS, "Clicked on Check Special Offers");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Check Special Offers");
            test.log(Status.FAIL, "Not Clicked on Check Special Offers");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_CheckSpecialOffers", test,"Not Clicked on Check Special Offers");
        }
    }

    // /**
    //  * Method Name: verifyUrl
    //  * Author Name: Jadav Meghana
    //  * Description: verifies the url of the page
    //  * Return Type: void
    //  * Parameter List: None
    //  */

    //  public void verifyUrl(String url) {
    //     try {
    //         helper.verifyWholeUrl(url);
    //         LoggerHandling.info("Clicked on Check Special Offers");
    //         test.log(Status.PASS, "Clicked on Check Special Offers");
    //     } catch (Exception e) {
    //         LoggerHandling.error("Not Clicked on Check Special Offers");
    //         test.log(Status.FAIL, "Not Clicked on Check Special Offers");
    //         ReportGenerator.attachScreenshotToReport("error_on_clicking_CheckSpecialOffers", test,"Not Clicked on Check Special Offers");
    //     }
    // }
    /**
     * Method Name: verifyUrlContains
     * Author Name: Jadav Meghana
     * Description: verifies the url of the page
     * Return Type: void
     * Parameter List: None
     */

     public void verifyUrlContains(String url) {
        try {
            helper.verifyUrlContains(url);
            LoggerHandling.info("verified url "+ url);
            test.log(Status.PASS, "verified url "+ url);
        } catch (Exception e) {
            LoggerHandling.error("unable to verify url "+ url);
            test.log(Status.FAIL, "unable to verify url "+ url);
            ReportGenerator.attachScreenshotToReport("error_on_clicking_CheckSpecialOffers", test,"Not Clicked on Check Special Offers");
        }
     }
    /*
     * Method Name: clickOnServices
     * Author Name: Shalini Behera
     * Description: This method is used to click on Services
     * Parameters: NA
     * Return Type: void
     */
    public void clickOnServices(){
        try{
            helper.clickOnElement(HomeDepotHomePageLocator.services);
            LoggerHandling.info("Clicked on Services");
            test.log(Status.PASS,"Clicked on Services");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorClickServices",test,"errorClickServices");
            LoggerHandling.error("Not clicked on Services");
            test.log(Status.FAIL,"Not clicked on Services");
        }
    }
    /*
     * Method Name: verifyServices
     * Author Name: Shalini Behera
     * Description: This method is used to verify Services
     * Parameters: NA
     * Return Type: void
     */
    public void verifyServices(String value){
        try{
            helper.assertText(HomeDepotHomePageLocator.servicesLabel,value);
            LoggerHandling.info("Verified Services Label");
            test.log(Status.PASS,"Verified Services Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifyServices",test,"errorVerifyServices");
            LoggerHandling.error("Not verified Services Label");
            test.log(Status.FAIL,"Not verified Services Label");
        }
    }
    /*
     * Method Name: selectInstallationServices
     * Author Name: Shalini Behera
     * Description: This method is used to click on Installation & Services
     * Parameters: NA
     * Return Type: void
     */
    public void selectInstallationServices(){
        try{
            helper.hoverOnElement(HomeDepotHomePageLocator.installationServices);
            helper.clickOnElement(HomeDepotHomePageLocator.installationServices);
            LoggerHandling.info("Clicked on Installation & Services");
            test.log(Status.PASS,"Clicked on Installation & Services");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorClickInstallationServices",test,"errorClickInstallationServices");
            LoggerHandling.error("Not clicked on Installation & Services");
            test.log(Status.FAIL,"Not clicked on Installation & Services");
        }
    }
    /*
     * Method Name: viewAllInstallationServices
     * Author Name: Shalini Behera
     * Description: This method is used to click on View All Installation & Services
     * Parameters: NA
     * Return Type: void
     */
    public void viewAllInstallationServices(){
        try{
            helper.clickOnElement(HomeDepotHomePageLocator.viewAllServices);
            LoggerHandling.info("Clicked on View All Installation & Services");
            test.log(Status.PASS,"Clicked on View All Installation & Services");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorViewAllInstallationServices",test,"errorViewAllInstallationServices");
            LoggerHandling.error("Not clicked on View All Installation & Services");
            test.log(Status.FAIL,"Not clicked on View All Installation & Services");
        }
    }
    /*
     * Method Name: clickOnShopAll
     * Author Name: Shalini Behera
     * Description: This method is used to click on Shop All
     * Parameters: NA
     * Return Type: void
     */
    public void clickOnShopAll(){
        try{
            helper.clickOnElement(HomeDepotHomePageLocator.shopAll);
            LoggerHandling.info("Clicked on Shop All");
            test.log(Status.PASS,"Clicked on Shop All");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorClickShopAll",test,"errorClickShopAll");
            LoggerHandling.error("Not clicked on Shop All");
            test.log(Status.FAIL,"Not clicked on Shop All");
        }

    }
    /*
     * Method Name: clickOnSavings
     * Author Name: Shalini Behera
     * Description: This method is used to click on Savings
     * Parameters: NA
     * Return Type: void
     */
    public void clickOnSavings(){
        try{
            helper.clickOnElement(HomeDepotHomePageLocator.savings);
            LoggerHandling.info("Clicked on Savings");
            test.log(Status.PASS,"Clicked on Savings");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorClickSavings",test,"errorClickSavings");
            LoggerHandling.error("Not clicked on Savings");
            test.log(Status.FAIL,"Not clicked on Savings");
        }
    }
    /*
     * Method Name: clickOnAllSavings
     * Author Name: Shalini Behera
     * Description: This method is used to click on All Savings
     * Parameters: NA
     * Return Type: void
     */
    public void clickOnAllSavings(){
        try{
            helper.clickOnElement(HomeDepotHomePageLocator.allSavings);
            LoggerHandling.info("Clicked on All Savings");
            test.log(Status.PASS,"Clicked on All Savings");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorClickAllSavings",test,"errorClickAllSavings");
            LoggerHandling.error("Not clicked on All Savings");
            test.log(Status.FAIL,"Not clicked on All Savings");
        }
    }
    /*
     * Method Name: clickOnShopByDepartment
     * Author Name: Shalini Behera
     * Description: This method is used to click on Shop By Department
     * Parameters: NA
     * Return Type: void
     */
    public void clickOnShopByDepartment(){
        try{
            helper.clickOnElement(HomeDepotHomePageLocator.shopByDepartment);
            LoggerHandling.info("Clicked on Shop By Department");
            test.log(Status.PASS,"Clicked on Shop By Department");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorClickShopByDepartment",test,"errorClickShopByDepartment");
            LoggerHandling.error("Not clicked on Shop By Department");
            test.log(Status.FAIL,"Not clicked on Shop By Department");
        }
    }
    /*
     * Method Name: verifyShopByDepartment
     * Author Name: Shalini Behera
     * Description: This method is used to verify Shop By Department Label
     * Parameters: NA
     * Return Type: void
     */
    public void verifyShopByDepartment(String value){
        try{
            helper.assertText(HomeDepotHomePageLocator.shopByDepartment,value);
            LoggerHandling.info("Verified Shop By Department Label");
            test.log(Status.PASS,"Verified Shop By Department Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifyShopByDepartment",test,"errorVerifyShopByDepartment");
            LoggerHandling.error("Not verified Shop By Department Label");
            test.log(Status.FAIL,"Not verified Shop By Department Label");
        }

    }
    /*
     * Method Name: clickOnAppliances
     * Author Name: Shalini Behera
     * Description: This method is used to click on Appliances
     * Parameters: NA
     * Return Type: void
     */
    public void clickOnAppliances(){
        try{
            helper.clickOnElement(HomeDepotHomePageLocator.appliances);
            LoggerHandling.info("Clicked on Appliances");
            test.log(Status.PASS,"Clicked on Appliances");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorClickAppliances",test,"errorClickAppliances");
            LoggerHandling.error("Not clicked on Appliances");
            test.log(Status.FAIL,"Not clicked on Appliances");
        }
    }
    /*
     * Method Name: verifyAppliances
     * Author Name: Shalini Behera
     * Description: This method is used to verify Appliances Label
     * Parameters: NA
     * Return Type: void
     */
    public void verifyAppliances(String value){
        try{
            helper.assertText(HomeDepotHomePageLocator.appliances,value);
            LoggerHandling.info("Verified Appliances Label");
            test.log(Status.PASS,"Verified Appliances Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifyAppliances",test,"errorVerifyAppliances");
            LoggerHandling.error("Not verified Appliances Label");
            test.log(Status.FAIL,"Not verified Appliances Label");
        }
    }
    /*
     * Method Name: clickOnAllAppliances
     * Author Name: Shalini Behera
     * Description: This method is used to click on All Appliances
     * Parameters: NA
     * Return Type: void
     */
    public void clickOnAllAppliances(){
        try{
            helper.clickOnElement(HomeDepotHomePageLocator.allAppliances);
            LoggerHandling.info("Clicked on All Appliances");
            test.log(Status.PASS,"Clicked on All Appliances");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorClickAllAppliances",test,"errorClickAllAppliances");
            LoggerHandling.error("Not clicked on All Appliances");
            test.log(Status.FAIL,"Not clicked on All Appliances");
        }
    }
    /*
     * Method Name: verifyAllAppliances
     * Author Name: Shalini Behera
     * Description: This method is used to verify All Appliances Label
     * Parameters: NA
     * Return Type: void
     */
    public void verifyAllAppliances(String value){
        try{
            helper.assertText(HomeDepotHomePageLocator.appliances,value);
            LoggerHandling.info("Verified Shop All Appliances Label");
            test.log(Status.PASS,"Verified Shop All Appliances Label");
        }catch(Exception e){
            ReportGenerator.attachScreenshotToReport("errorVerifyAllAppliances",test,"errorVerifyAllAppliances");
            LoggerHandling.error("Not verified Shop All Appliances Label");
            test.log(Status.FAIL,"Not verified Shop All Appliances Label");
        }
    }
    /**
     * Method Name: clickOnSearchBar
     * Description: Clicks on the search bar element on the Home Depot homepage.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnSearchBar(){
        try {
            helper.clickOnElement(HomeDepotHomePageLocator.searchBar);
            LoggerHandling.info("click on search bar");
            test.log(Status.INFO, "click on search bar");
        } catch (Exception e) {
            LoggerHandling.error("not click on search bar");
            test.log(Status.FAIL, "not click on search bar");
            ReportGenerator.attachScreenshotToReport("not click on search bar", test, "not click on search bar");
        }
    }
    /**
     * Method Name: sendDataOnSearchBar
     * Description: Sends the text "wrench" to the search bar element.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void sendDataOnSearchBar(String value){
        try {
            helper.sendData(HomeDepotHomePageLocator.searchBar, value);
            LoggerHandling.info("data send on search bar");
            test.log(Status.INFO, "data send on search bar");
        } catch (Exception e) {
            LoggerHandling.error("no data on search bar");
            test.log(Status.FAIL, "no data on search bar");
            ReportGenerator.attachScreenshotToReport("no data on search", test, "no data on search bar");
        }
    }
    
    /**
     * Method Name: clickOnSearchIcon
     * Description: Clicks on the search icon to initiate the search.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnSearchIcon(){
        try {
            helper.clickOnElement(HomeDepotHomePageLocator.searchIcon);
            LoggerHandling.info("click on search icon");
            test.log(Status.INFO, "click on search icon");
        } catch (Exception e) {
            LoggerHandling.error("not click on search icon");
            test.log(Status.FAIL, "not click on search icon");
            ReportGenerator.attachScreenshotToReport("not click on search icon", test, "not click on search icon");
        }
    }
    
    
    /**
     * Method Name: clickOnDiy
     * Description: Clicks on the DIY section on the Home Depot homepage.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

     public void clickOnDiy(){
        try {
            helper.clickOnElement(HomeDepotHomePageLocator.DIY);
            LoggerHandling.info("click on DIY");
            test.log(Status.INFO, "click on DIY");
        } catch (Exception e) {
            LoggerHandling.error("not click on DIY");
            test.log(Status.FAIL, "not click on DIY");
            ReportGenerator.attachScreenshotToReport("not click on DIY", test, "not click on DIY");
        }
    }
    
    /**
     * Method Name: clickOnFreeWorkshops
     * Description: Clicks on the Free Workshops section under DIY.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnFreeWorkshops(){
        try {
            helper.clickOnElement(HomeDepotHomePageLocator.freeWorkshops);
            LoggerHandling.info("click on freeWorkshops");
            test.log(Status.INFO, "click on freeWorkshops");
        } catch (Exception e) {
            LoggerHandling.error("not click on freeWorkshops");
            test.log(Status.FAIL, "not click on freeWorkshops");
            ReportGenerator.attachScreenshotToReport("not click on freeWorkshops", test, "not click on freeWorkshops");
        }
    }
    
    /**
     * Method Name: clickOnKidsWorkshop
     * Description: Clicks on the Kids Workshop section under Free Workshops.
     *              Logs the action and attaches a screenshot to the report in case of failure.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void clickOnKidsWorkshop(){
        try {
            helper.clickOnElement(HomeDepotHomePageLocator.kidsworkshop);
            LoggerHandling.info("click on kidsworkshop");
            test.log(Status.INFO, "click on kidsworkshop");
        } catch (Exception e) {
            LoggerHandling.error("not click on kidsworkshop");
            test.log(Status.FAIL, "not click on kidsworkshop");
            ReportGenerator.attachScreenshotToReport("not click on kidsworkshop", test, "not click on kidsworkshop");
        }
    }
    
    /**
     * Method Name: workflowForTC4
     * Description: Executes the workflow for Test Case 4 by clicking on DIY,
     *              Free Workshops, and Kids Workshop sequentially.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    public void workflowForTC4(){
        clickOnDiy();
        clickOnFreeWorkshops();
        clickOnKidsWorkshop();
    }

    /**
     * Method Name: clickOnBuildingMaterials
     * Author Name: Krishna
     * Description: Clicks on the "Building Materials" element on the Home Depot home page
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnBuildingMaterials(){
        try {
            helper.clickOnElement(HomeDepotHomePageLocator.buildingMaterials);
            test.log(Status.PASS, "clicked on Building Materials");
            LoggerHandling.info("clicked on Building Materials");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            test.log(Status.FAIL, "unable to click on building materials");
            LoggerHandling.error("unable to click on building materials");
        }
    }

    /**
     * Method Name: verifyLabel
     * Author Name: Krishna
     * Description: Clicks on the "Building Materials" element on the Home Depot home page
     * Return Type: void
     * Parameter List: None
     */
    public void verifyLabel(String label){
        try {
            helper.assertText(BuildingMaterialsPageLocator.buildingMaterialLabels, label);
            test.log(Status.PASS, "verify store locator");
            LoggerHandling.info("verify store locator");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            test.log(Status.FAIL, "unable to Verify label");
            LoggerHandling.error("unable to verify label");
        }
    }

    /**
     * Method Name: clickOnCheckOrderStatus
     * Author Name: Abhinav
     * Description: Clicks on the 'Check Order Status' element on the Home Depot Home page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnCheckOrderStatus() {
        try {
            helper.jsScrollToElement(HomeDepotHomePageLocator.checkOrderStatus);
            helper.clickOnElement(HomeDepotHomePageLocator.checkOrderStatus);
            LoggerHandling.info("Clicked on Check Order Status");
            test.log(Status.PASS, "Clicked on Check Order Status");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Check Order Status");
            test.log(Status.FAIL, "Not Clicked on Check Order Status");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_checkOrderStatus", test, "Not Clicked on Check Order Status");
        }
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
            helper.scrollToFooter();
            helper.clickOnElement(locator);
            test.log(Status.PASS, "click on terms");
            LoggerHandling.info("click on terms");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            test.log(Status.FAIL, "unable to click on element");
            LoggerHandling.error("unable to click on element");
        }
    }
    /* 
     * Method Name: clickOnCreditOffers
     * Author Name: Abhinav
     * Description: Clicks on the 'Credit Offers' element on the Home Depot Home page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnCreditOffers() {
        try {
            helper.jsScrollToElement(HomeDepotHomePageLocator.creditOffers);
            helper.clickOnElement(HomeDepotHomePageLocator.creditOffers);
            LoggerHandling.info("Clicked on Credit Offers");
            test.log(Status.PASS, "Clicked on Credit Offers");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Credit Offers");
            test.log(Status.FAIL, "Not Clicked on Credit Offers");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_creditOffers", test, "Not Clicked on Credit Offers");
        }
    }

    /**
     * Method Name: verifyUrl
     * Author Name: Krishna
     * Author Name: Abhinav
     * Description: Verifies that the current URL contains the expected path segment and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void verifyUrl(String url) {
        try {
            helper.verifyWholeUrl(url);
            LoggerHandling.info("Verified Url "+ url);
            test.log(Status.PASS, "Verified Url " + url);
        }catch(Exception e){
            LoggerHandling.error("Not Verified Url");
            test.log(Status.FAIL, "Not Verified Url");
        }
    }

    public void verifyUrlContaining(String url) {
        try {
            helper.verifyUrlContains(url);
            LoggerHandling.info("Verified Url "+url);
            test.log(Status.PASS, "Verified Url "+url);
        } catch (Exception e) {
            LoggerHandling.error("Not Verified Url");
            test.log(Status.FAIL, "Not Verified Url");
            ReportGenerator.attachScreenshotToReport("error_in_verifying_url", test, "Not Verified Url");
        }
    }
}
    
