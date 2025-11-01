package stepdefinition;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CitiRetailServicesPage;
import pages.CreditCenterPage;
import pages.HomeDepotHomePage;
import utils.Base;

public class ApplyingCreditCardStepDefinition extends Base {
    public ExtentTest test = Hooks.report.createTest("ApplyingCreditCard");
    HomeDepotHomePage homeDepotHomePage = new HomeDepotHomePage(driver, test);
    CreditCenterPage creditCenterPage = new CreditCenterPage(driver, test);
    CitiRetailServicesPage citiRetailServicesPage = new CitiRetailServicesPage(driver, test);

    /*
     * Method Name: the_user_clicks_on_the_credit_offers_link
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "Credit Offers" link on the
     * Home Depot homepage.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Credit Offers link")
    public void the_user_clicks_on_the_credit_offers_link() {
        homeDepotHomePage.clickOnCreditOffers();
    }

    /*
     * Method Name: the_credit_center_page_should_display_the_text
     * Author Name: Abhinav
     * Description: Verifies that the Credit Center page displays the expected text.
     * Return Type: void
     * Parameter List: String string
     */
    @When("the Credit Center page should display the text {string}")
    public void the_credit_center_page_should_display_the_text(String string) {
        creditCenterPage.verifyText(prop.getProperty("creditText"));
    }

    /*
     * Method Name: the_user_clicks_on_the_apply_now_button
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "Apply Now" button on the
     * Credit Center page.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Apply Now button")
    public void the_user_clicks_on_the_apply_now_button() {
        creditCenterPage.clickOnApplyNow();
    }

    /*
     * Method Name: the_user_clicks_on_the_first_name_field
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "First Name" field on the Citi
     * Retail Services page.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the First Name field")
    public void the_user_clicks_on_the_first_name_field() {
        citiRetailServicesPage.clickOnFirstName();
    }

    /*
     * Method Name: the_user_enters_a_valid_first_name_from_excel
     * Author Name: Abhinav
     * Description: Enters a valid first name into the field using data from an
     * Excel sheet.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user enters a valid First Name from Excel")
    public void the_user_enters_a_valid_first_name_from_excel() {
        citiRetailServicesPage.enterFirstName();
    }

    /*
     * Method Name: the_user_clicks_on_the_last_name_field
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "Last Name" field.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Last Name field")
    public void the_user_clicks_on_the_last_name_field() {
        citiRetailServicesPage.clickOnLastName();
    }

    /*
     * Method Name: the_user_enters_a_valid_last_name_from_excel
     * Author Name: Abhinav
     * Description: Enters a valid last name into the field using data from an Excel
     * sheet.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user enters a valid Last Name from Excel")
    public void the_user_enters_a_valid_last_name_from_excel() {
        citiRetailServicesPage.enterLastName();
    }

    /*
     * Method Name: the_user_clicks_on_the_email_address_field
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "Email Address" field.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Email Address field")
    public void the_user_clicks_on_the_email_address_field() {
        citiRetailServicesPage.clickOnEmailAddress();
    }

    /*
     * Method Name: the_user_enters_a_valid_email_address_from_excel
     * Author Name: Abhinav
     * Description: Enters a valid email address using data from an Excel sheet.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user enters a valid Email Address from Excel")
    public void the_user_enters_a_valid_email_address_from_excel() {
        citiRetailServicesPage.enterEmailAddress();
    }

    /*
     * Method Name: the_user_clicks_on_the_phone_number_field
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "Phone Number" field.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Phone Number field")
    public void the_user_clicks_on_the_phone_number_field() {
        citiRetailServicesPage.clickOnPhoneNumber();
    }

    /*
     * Method Name: the_user_enters_a_valid_phone_number_from_excel
     * Author Name: Abhinav
     * Description: Enters a valid phone number using data from an Excel sheet.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user enters a valid Phone Number from Excel")
    public void the_user_enters_a_valid_phone_number_from_excel() {
        citiRetailServicesPage.enterPhoneNumber();
    }

    /*
     * Method Name: the_user_clicks_on_the_continue_button
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "Continue" button.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Continue button")
    public void the_user_clicks_on_the_continue_button() {
        citiRetailServicesPage.clickOnContinue();
    }

    /*
     * Method Name: the_user_clicks_on_the_street_address_field
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "Street Address" field.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Street Address field")
    public void the_user_clicks_on_the_street_address_field() {
        citiRetailServicesPage.clickOnStreetAddress();
    }

    /*
     * Method Name: the_user_enters_the_street_address_from_the_excel_sheet
     * Author Name: Abhinav
     * Description: Enters the street address using data from an Excel sheet.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user enters the street address from the Excel sheet")
    public void the_user_enters_the_street_address_from_the_excel_sheet() {
        citiRetailServicesPage.enterStreetAddress();
    }

    /*
     * Method Name: the_user_clicks_on_the_city_field
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "City" field.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the City field")
    public void the_user_clicks_on_the_city_field() {
        citiRetailServicesPage.clickOnCity();
    }

    /*
     * Method Name: the_user_enters_the_city_from_the_excel_sheet
     * Author Name: Abhinav
     * Description: Enters the city using data from an Excel sheet.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user enters the city from the Excel sheet")
    public void the_user_enters_the_city_from_the_excel_sheet() {
        citiRetailServicesPage.enterCity();
    }

    /*
     * Method Name: the_user_selects_dc_from_the_state_dropdown
     * Author Name: Abhinav
     * Description: Selects "DC" from the state dropdown menu.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user selects DC from the State dropdown")
    public void the_user_selects_dc_from_the_state_dropdown() {
        citiRetailServicesPage.selectState();
    }

    /*
     * Method Name: the_user_clicks_on_the_zip_code_field
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "Zip Code" field.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Zip Code field")
    public void the_user_clicks_on_the_zip_code_field() {
        citiRetailServicesPage.clickOnZipCode();
    }

    /*
     * Method Name: the_user_enters_the_zip_code_from_the_excel_sheet
     * Author Name: Abhinav
     * Description: Enters the zip code using data from an Excel sheet.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user enters the zip code from the Excel sheet")
    public void the_user_enters_the_zip_code_from_the_excel_sheet() {
        citiRetailServicesPage.enterZipCode();
    }

    /*
     * Method Name: the_user_clicks_on_the_continue1_button
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the second "Continue" button in the
     * form.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Continue1 button")
    public void the_user_clicks_on_the_continue1_button() {
        citiRetailServicesPage.clickOnContinue1();
    }

    /*
     * Method Name: the_user_selects_rent_as_the_residence_status
     * Author Name: Abhinav
     * Description: Selects "Rent" as the residence status from the dropdown.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user selects Rent as the residence status")
    public void the_user_selects_rent_as_the_residence_status() {
        citiRetailServicesPage.selectResidenceStatus();
    }

    /*
     * Method Name: the_user_clicks_on_the_monthly_housing_payment_field
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "Monthly Housing Payment"
     * field.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Monthly Housing Payment field")
    public void the_user_clicks_on_the_monthly_housing_payment_field() {
        citiRetailServicesPage.clickOnMonthlyHousingPayment();
    }

    /*
     * Method Name: the_user_enters_the_monthly_housing_payment_from_the_excel_sheet
     * Author Name: Abhinav
     * Description: Enters the monthly housing payment value into the form using
     * data retrieved from an Excel sheet.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user enters the monthly housing payment from the Excel sheet")
    public void the_user_enters_the_monthly_housing_payment_from_the_excel_sheet() {
        citiRetailServicesPage.enterMonthlyHousingPayment();
    }

    /*
     * Method Name: the_user_clicks_on_the_total_annual_net_income_field
     * Author Name: Abhinav
     * Description: Simulates a user clicking on the "Total Annual Net Income" field
     * in the application form.
     * Return Type: void
     * Parameter List: None
     */
    @When("the user clicks on the Total Annual Net Income field")
    public void the_user_clicks_on_the_total_annual_net_income_field() {
        citiRetailServicesPage.clickOnTotalAnnualNetIncome();
    }

    /*
     * Method Name: the_user_enters_the_total_annual_net_income_from_the_excel_sheet
     * Author Name: Abhinav
     * Description: Enters the total annual net income value using data retrieved
     * from an Excel sheet.
     * Return Type: void
     * Parameter List: None
     */
    @Then("the user enters the total annual net income from the Excel sheet")
    public void the_user_enters_the_total_annual_net_income_from_the_excel_sheet() {
        citiRetailServicesPage.enterTotalAnnualNetIncome();
    }
}
