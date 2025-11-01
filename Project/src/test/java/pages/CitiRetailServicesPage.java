package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.CitiRetailServicesPageLocator;
import utils.ExcelReaderFromFile;
import utils.LoggerHandling;
import utils.ReportGenerator;
import utils.WebDriverHelper;

public class CitiRetailServicesPage {
    public WebDriver driver;
    public WebDriverHelper helper;
    public ExtentTest test;

    /**
     * Method Name: CitiRetailServicesPage
     * Author Name: Abhinav
     * Description: Constructor to initialize WebDriver and ExtentTest objects and create WebDriverHelper instance
     * Return Type: Constructor (no return type)
     * Parameter List: WebDriver driver, ExtentTest test
     */
    public CitiRetailServicesPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelper(driver, 10);
    }

    /**
     * Method Name: clickOnFirstName
     * Author Name: Abhinav
     * Description: Clicks on the 'First Name' input field on the Citi Retail Services page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnFirstName() {
        try {
            helper.clickOnElement(CitiRetailServicesPageLocator.firstName);
            LoggerHandling.info("Clicked on First Name");
            test.log(Status.PASS, "Clicked on Firs tName");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on First Name");
            test.log(Status.FAIL, "Not Clicked on First Name");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_firstName", test, "Not Clicked on First Name");
        }
    }

    /**
     * Method Name: enterFirstName
     * Author Name: Abhinav
     * Description: Enters the first name into the corresponding input field on the
     * Citi Retail Services page using data from an Excel sheet and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void enterFirstName() {
        try {
            helper.sendData(CitiRetailServicesPageLocator.firstName, ExcelReaderFromFile.readData("Sheet1", 0, 0));
            LoggerHandling.info("Entered First Name");
            test.log(Status.PASS, "Entered First Name");
        } catch (Exception e) {
            LoggerHandling.error("Not Entered First Name");
            test.log(Status.FAIL, "Not Entered First Name");
            ReportGenerator.attachScreenshotToReport("error_on_entering_firstName", test, "Not Entered First Name");
        }
    }

    /**
     * Method Name: clickOnLastName
     * Author Name: Abhinav
     * Description: Clicks on the 'Last Name' input field on the Citi Retail Services page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnLastName() {
        try {
            helper.clickOnElement(CitiRetailServicesPageLocator.lastName);
            LoggerHandling.info("Clicked on Last Name");
            test.log(Status.PASS, "Clicked on Last Name");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Last Name");
            test.log(Status.FAIL, "Not Clicked on Last Name");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_lastName", test, "Not Clicked on Last Name");
        }
    }

    /**
     * Method Name: enterLastName
     * Author Name: Abhinav
     * Description: Enters the last name into the corresponding input field on the
     * Citi Retail Services page using data from an Excel sheet and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void enterLastName() {
        try {
            helper.sendData(CitiRetailServicesPageLocator.lastName, ExcelReaderFromFile.readData("Sheet1", 0, 1));
            LoggerHandling.info("Entered Last Name");
            test.log(Status.PASS, "Entered Last Name");
        } catch (Exception e) {
            LoggerHandling.error("Not Entered Last Name");
            test.log(Status.FAIL, "Not Entered Last Name");
            ReportGenerator.attachScreenshotToReport("error_on_entering_lastName", test, "Not Entered Last Name");
        }
    }

    /**
     * Method Name: clickOnEmailAddress
     * Author Name: Abhinav
     * Description: Clicks on the 'Email Address' input field on the Citi Retail Services page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnEmailAddress() {
        try {
            helper.clickOnElement(CitiRetailServicesPageLocator.emailAddress);
            LoggerHandling.info("Clicked on Email Address");
            test.log(Status.PASS, "Clicked on Email Address");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Email Address");
            test.log(Status.FAIL, "Not Clicked on Email Address");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_emailAddress", test,
                    "Not Clicked on Email Address");
        }
    }

    /**
     * Method Name: enterEmailAddress
     * Author Name: Abhinav
     * Description: Enters the email address into the corresponding input field on
     * the Citi Retail Services page using data from an Excel sheet and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void enterEmailAddress() {
        try {
            helper.sendData(CitiRetailServicesPageLocator.emailAddress, ExcelReaderFromFile.readData("Sheet1", 0, 2));
            LoggerHandling.info("Entered Email Address");
            test.log(Status.PASS, "Entered Email Address");
        } catch (Exception e) {
            LoggerHandling.error("Not Entered Email Address");
            test.log(Status.FAIL, "Not Entered Email Address");
            ReportGenerator.attachScreenshotToReport("error_on_entering_emailAddress", test,
                    "Not Entered Email Address");
        }
    }

    /**
     * Method Name: clickOnPhoneNumber
     * Author Name: Abhinav
     * Description: Clicks on the 'Phone Number' input field on the Citi Retail Services page and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnPhoneNumber() {
        try {
            helper.clickOnElement(CitiRetailServicesPageLocator.phoneNumber);
            LoggerHandling.info("Clicked on Phone Number");
            test.log(Status.PASS, "Clicked on Phone Number");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Phone Number");
            test.log(Status.FAIL, "Not Clicked on Phone Number");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_phoneNumber", test,
                    "Not Clicked on Phone Number");
        }
    }

    /**
     * Method Name: enterPhoneNumber
     * Author Name: Abhinav
     * Description: Enters the phone number into the corresponding input field on
     * the Citi Retail Services page using data from an Excel sheet and logs the result.
     * Return Type: void
     * Parameter List: None
     */
    public void enterPhoneNumber() {
        try {
            helper.sendData(CitiRetailServicesPageLocator.phoneNumber, ExcelReaderFromFile.readData("Sheet1", 0, 3));
            LoggerHandling.info("Entered Phone Number");
            test.log(Status.PASS, "Entered Phone Number");
        } catch (Exception e) {
            LoggerHandling.error("Not Entered Phone Number");
            test.log(Status.FAIL, "Not Entered Phone Number");
            ReportGenerator.attachScreenshotToReport("error_on_entering_phoneNumber", test, "Not Entered Phone Number");
        }
    }

    // /**
    //  * Method Name: scrollTillContinue
    //  * Author Name: Abhinav
    //  * Description: Scrolls to the 'Continue' button on the Citi Retail Services
    //  * page using JavaScript and logs the result. Captures a screenshot if scrolling fails.
    //  * Return Type: void
    //  * Parameter List: None
    //  */
    // public void scrollTillContinue() {
    //     try {
            
    //         LoggerHandling.info("Scrolled Till Continue");
    //         test.log(Status.PASS, "Scrolled Till Continue");
    //     } catch (Exception e) {
    //         LoggerHandling.error("Not Scrolled Till Continue");
    //         test.log(Status.FAIL, "Not Scrolled Till Continue");
    //         ReportGenerator.attachScreenshotToReport("error_on_scrolling_till_continue", test,
    //                 "Not Scrolled Till Continue");
    //     }
    // }

    /**
     * Method Name: clickOnContinue
     * Author Name: Abhinav
     * Description: Clicks on the 'Continue' button on the Citi Retail Services page
     * using a helper method and logs the result. Captures a screenshot if the click action fails.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnContinue() {
        try {
            helper.jsScrollToElement(CitiRetailServicesPageLocator.continu);
            helper.clickOnElement(CitiRetailServicesPageLocator.continu);
            LoggerHandling.info("Clicked on Continue");
            test.log(Status.PASS, "Clicked on Continue");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Continue");
            test.log(Status.FAIL, "Not Clicked on Continue");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_continue", test, "Not Clicked on Continue");
        }
    }

    public void fillDetailsFirstPage() {
        try {
            clickOnFirstName();
            enterFirstName();
            clickOnLastName();
            enterLastName();
            clickOnEmailAddress();
            enterEmailAddress();
            clickOnPhoneNumber();
            enterPhoneNumber();
            //scrollTillContinue();
            clickOnContinue();
        } catch (Exception e) {
            LoggerHandling.error("error in fillDetailsFirstPage");
        }
    }

    // Second Method

    /**
     * Method Name: clickOnStreetAddress
     * Author Name: Abhinav
     * Description: Clicks on the 'Street Address' input field on the Citi Retail Services page
     * using a helper method and logs the result. Captures a screenshot if the click action fails.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnStreetAddress() {
        try {
            helper.clickOnElement(CitiRetailServicesPageLocator.streetAddress);
            LoggerHandling.info("Clicked on Street Address");
            test.log(Status.PASS, "Clicked on Street Address");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Street Address");
            test.log(Status.FAIL, "Not Clicked on Street Address");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_streetAddress", test,
                    "Not Clicked on Street Address");
        }
    }

    /**
     * Method Name: enterStreetAddress
     * Author Name: Abhinav
     * Description: Enters the street address into the corresponding input field on
     * the Citi Retail Services page using data from an Excel sheet and logs the result.
     * Captures a screenshot if data entry fails.
     * Return Type: void
     * Parameter List: None
     */
    public void enterStreetAddress() {
        try {
            helper.sendData(CitiRetailServicesPageLocator.streetAddress, ExcelReaderFromFile.readData("Sheet1", 0, 4));
            LoggerHandling.info("Entered Street Address");
            test.log(Status.PASS, "Entered Street Address");
        } catch (Exception e) {
            LoggerHandling.error("Not Entered Street Address");
            test.log(Status.FAIL, "Not Entered Street Address");
            ReportGenerator.attachScreenshotToReport("error_on_entering_streetAddress", test,
                    "Not Entered Street Address");
        }
    }

    /**
     * Method Name: clickOnCity
     * Author Name: Abhinav
     * Description: Clicks on the 'City' input field on the Citi Retail Services page
     * using a helper method and logs the result. Captures a screenshot if the click action fails.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnCity() {
        try {
            helper.clickOnElement(CitiRetailServicesPageLocator.city);
            LoggerHandling.info("Clicked on City");
            test.log(Status.PASS, "Clicked on City");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on City");
            test.log(Status.FAIL, "Not Clicked on City");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_city", test, "Not Clicked on City");
        }
    }

    /**
     * Method Name: enterCity
     * Author Name: Abhinav
     * Description: Enters the city name into the corresponding input field on
     * the Citi Retail Services page using data from an Excel sheet and logs the result.
     * Captures a screenshot if data entry fails.
     * Return Type: void
     * Parameter List: None
     */
    public void enterCity() {
        try {
            helper.sendData(CitiRetailServicesPageLocator.city, ExcelReaderFromFile.readData("Sheet1", 0, 5));
            LoggerHandling.info("Entered City");
            test.log(Status.PASS, "Entered City");
        } catch (Exception e) {
            LoggerHandling.error("Not Entered City");
            test.log(Status.FAIL, "Not Entered City");
            ReportGenerator.attachScreenshotToReport("error_on_entering_city", test, "Not Entered City");
        }
    }

    /**
     * Method Name: selectState
     * Author Name: Abhinav
     * Description: Selects the state 'DC' from the dropdown on the Citi Retail Services page
     * using a helper method and logs the result. Captures a screenshot if the selection fails.
     * Return Type: void
     * Parameter List: None
     */
    public void selectState() {
        try {
            helper.selectDropdownByVisibleText(CitiRetailServicesPageLocator.state, "DC");
            LoggerHandling.info("Selected DC");
            test.log(Status.PASS, "Selected DC");
        } catch (Exception e) {
            LoggerHandling.error("Not Selected DC");
            test.log(Status.FAIL, "Not Selected DC");
            ReportGenerator.attachScreenshotToReport("error_on_selecting_state", test, "Not Selected DC");
        }
    }

    /**
     * Method Name: clickOnZipCode
     * Author Name: Abhinav
     * Description: Clicks on the 'Zip Code' input field on the Citi Retail Services page
     * using a helper method and logs the result. Captures a screenshot if the click action fails.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnZipCode() {
        try {
            helper.clickOnElement(CitiRetailServicesPageLocator.zipCode);
            LoggerHandling.info("Clicked on Zip Code");
            test.log(Status.PASS, "Clicked on Zip Code");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Zip Code");
            test.log(Status.FAIL, "Not Clicked on Zip Code");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_zipCode", test, "Not Clicked on Zip Code");
        }
    }

    /**
     * Method Name: enterZipCode
     * Author Name: Abhinav
     * Description: Enters the zip code into the corresponding input field on
     * the Citi Retail Services page using data from an Excel sheet and logs the result.
     * Captures a screenshot if data entry fails.
     * Return Type: void
     * Parameter List: None
     */
    public void enterZipCode() {
        try {
            helper.sendData(CitiRetailServicesPageLocator.zipCode, ExcelReaderFromFile.readData("Sheet1", 0, 6));
            LoggerHandling.info("Entered Zip Code");
            test.log(Status.PASS, "Entered Zip Code");
        } catch (Exception e) {
            LoggerHandling.error("Not Entered Zip Code");
            test.log(Status.FAIL, "Not Entered Zip Code");
            ReportGenerator.attachScreenshotToReport("error_on_entering_zipCode", test, "Not Entered Zip Code");
        }
    }

    /**
     * Method Name: clickOnContinue1
     * Author Name: Abhinav
     * Description: Clicks on the secondary 'Continue' button on the Citi Retail Services page
     * using a helper method and logs the result. Captures a screenshot if the click action fails.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnContinue1() {
        try {
            helper.clickOnElement(CitiRetailServicesPageLocator.continu1);
            LoggerHandling.info("Clicked on Continue");
            test.log(Status.PASS, "Clicked on Continue");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Continue");
            test.log(Status.FAIL, "Not Clicked on Continue");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_continue", test, "Not Clicked on Continue");
        }
    }

    public void fillDetailsSecondPage() {
        try {
            clickOnStreetAddress();
            enterStreetAddress();
            clickOnCity();
            enterCity();
            selectState();
            clickOnZipCode();
            enterZipCode();
            clickOnContinue1();
        } catch (Exception e) {
            LoggerHandling.error("error in fillDetailsSecondPage()");
        }
    }

    // Third Method
 
    /**
     * Method Name: selectResidenceStatus
     * Author Name: Abhinav
     * Description: Selects the residence status 'Rent' from the dropdown on the Citi Retail Services page
     * using a helper method and logs the result. Captures a screenshot if the selection fails.
     * Return Type: void
     * Parameter List: None
     */
    public void selectResidenceStatus() {
        try {
            helper.selectDropdownByVisibleText(CitiRetailServicesPageLocator.residenceStatus, "Rent");
            LoggerHandling.info("Selected Rent");
            test.log(Status.PASS, "Selected Rent");
        } catch (Exception e) {
            LoggerHandling.error("Not Selected Rent");
            test.log(Status.FAIL, "Not Selected Rent");
            ReportGenerator.attachScreenshotToReport("error_on_selecting_rent", test, "Not Selected Rent");
        }
    }

    /**
     * Method Name: clickOnMonthlyHousingPayment
     * Author Name: Abhinav
     * Description: Clicks on the 'Monthly Housing Payment' input field on the Citi Retail Services page
     * using a helper method and logs the result. Captures a screenshot if the click action fails.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnMonthlyHousingPayment() {
        try {
            helper.clickOnElement(CitiRetailServicesPageLocator.monthlyHousingPayment);
            LoggerHandling.info("Clicked on Monthly Housing Payment");
            test.log(Status.PASS, "Clicked on Monthly Housing Payment");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Monthly Housing Payment");
            test.log(Status.FAIL, "Not Clicked on Monthly Housing Payment");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_monthlyHousingPayment", test,"Not Clicked on Monthly Housing Payment");
        }
    }

    /**
     * Method Name: enterMonthlyHousingPayment
     * Author Name: Abhinav
     * Description: Enters the monthly housing payment into the corresponding input field on
     * the Citi Retail Services page using data from an Excel sheet and logs the result. Captures a screenshot if data entry fails.
     * Return Type: void
     * Parameter List: None
     */
    public void enterMonthlyHousingPayment() {
        try {
            helper.sendData(CitiRetailServicesPageLocator.monthlyHousingPayment,
            ExcelReaderFromFile.readData("Sheet1", 0, 7));
            LoggerHandling.info("Entered Monthly Housing Payment");
            test.log(Status.PASS, "Entered Monthly Housing Payment");
        } catch (Exception e) {
            LoggerHandling.error("Not Entered Monthly Housing Payment");
            test.log(Status.FAIL, "Not Entered Monthly Housing Payment");
            ReportGenerator.attachScreenshotToReport("error_on_entering_monthlyHousingPayment", test,"Not Entered Monthly Housing Payment");
        }
    }

    /**
     * Method Name: clickOnTotalAnnualNetIncome
     * Author Name: Abhinav
     * Description: Clicks on the 'Total Annual Net Income' input field on the Citi Retail Services page
     * using a helper method and logs the result. Captures a screenshot if the click action fails.
     * Return Type: void
     * Parameter List: None
     */
    public void clickOnTotalAnnualNetIncome() {
        try {
            helper.clickOnElement(CitiRetailServicesPageLocator.totalAnnualNetIncome);
            LoggerHandling.info("Clicked on Total Annual Net Income");
            test.log(Status.PASS, "Clicked on Total Annual Net Income");
        } catch (Exception e) {
            LoggerHandling.error("Not Clicked on Total Annual Net Income");
            test.log(Status.FAIL, "Not Clicked on Total Annual Net Income");
            ReportGenerator.attachScreenshotToReport("error_on_clicking_totalAnnualNetIncome", test,"Not Clicked on Total Annual Net Income");
        }
    }

    /**
     * Method Name: enterTotalAnnualNetIncome
     * Author Name: Abhinav
     * Description: Enters the total annual net income into the corresponding input field on
     * the Citi Retail Services page using data from an Excel sheet and logs the result. Captures a screenshot if data entry fails.
     * Return Type: void
     * Parameter List: None
     */
    public void enterTotalAnnualNetIncome() {
        try {
            helper.sendData(CitiRetailServicesPageLocator.totalAnnualNetIncome,
            ExcelReaderFromFile.readData("Sheet1", 0, 8));
            LoggerHandling.info("Entered Total Annual Net Income");
            test.log(Status.PASS, "Entered Total Annual Net Income");
        } catch (Exception e) {
            LoggerHandling.error("Not Entered Total Annual Net Income");
            test.log(Status.FAIL, "Not Entered Total Annual Net Income");
            ReportGenerator.attachScreenshotToReport("error_on_entering_totalAnnualNetIncome", test,"Not Entered Total Annual Net Income");
        }
    }

    public void fillDetailsThirdPage() {
        try {
            selectResidenceStatus();
            clickOnMonthlyHousingPayment();
            enterMonthlyHousingPayment();
            clickOnTotalAnnualNetIncome();
            enterTotalAnnualNetIncome();
        } catch (Exception e) {
            LoggerHandling.error("error in fillDetailsThirdPage");
        }
    }
}
