package stepdefinition;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomeDepotHomePage;
import pages.KidsWorkshpohPage;
import utils.Base;

public class WorkShopRegistrationStepDefinition extends Base{
    public ExtentTest test=Hooks.report.createTest("WorkShopRegistration");
    HomeDepotHomePage homeDepotHomePage=new HomeDepotHomePage(driver, test);
    KidsWorkshpohPage kidsWorkshpohPage=new KidsWorkshpohPage(driver, test);
    
    /**
     * Method Name: the_user_is_on_the_home_depot_homepage_and_clicks_on_free_workshop
     * Description: Navigates to the DIY section and clicks on Free Workshops.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    @Given("the user is on the Home Depot homepage and clicks on free workshop")
    public void the_user_is_on_the_home_depot_homepage_and_clicks_on_free_workshop() {
        homeDepotHomePage.clickOnDiy();
	    homeDepotHomePage.clickOnFreeWorkshops();
    }
    
    /**
     * Method Name: the_user_navigates_to_the_kids_workshop_registration_page
     * Description: Clicks on the Kids Workshop link to open the registration page.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    @When("the user navigates to the Kids Workshop registration page")
    public void the_user_navigates_to_the_kids_workshop_registration_page() {
        homeDepotHomePage.clickOnKidsWorkshop();
    }
    
    /**
     * Method Name: the_user_clicks_on_register_now
     * Description: Clicks on the "Register Now" button to begin registration.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    @When("the user clicks on Register Now")
    public void the_user_clicks_on_register_now() {
        kidsWorkshpohPage.clickOnRegisterNow();
    }
    
    /**
     * Method Name: the_user_enters_first_name
     * Description: Enters the first name into the registration form.
     * Author: Abinesh R
     * Parameters: String
     * Return Type: void
     */

    @When("the user enters first name {string}")
    public void the_user_enters_first_name(String string) {
        kidsWorkshpohPage.clickOnFirstName();
	    kidsWorkshpohPage.sendDataFirstName(string);
    }
    
    /**
     * Method Name: the_user_enters_last_name
     * Description: Enters the last name into the registration form.
     * Author: Abinesh R
     * Parameters: String
     * Return Type: void
     */

    @When("the user enters last name {string}")
    public void the_user_enters_last_name(String string) {
        kidsWorkshpohPage.clickOnLastName();
	    kidsWorkshpohPage.sendDataLastName(string);
    }
    
    /**
     * Method Name: the_user_enters_email
     * Description: Enters the email address into the registration form.
     * Author: Abinesh R
     * Parameters: String
     * Return Type: void
     */

    @When("the user enters email {string}")
    public void the_user_enters_email(String string) {
        kidsWorkshpohPage.clickOnEmail();
	    kidsWorkshpohPage.sendDataEmail(string);
    }
    
    /**
     * Method Name: the_user_selects_a_workshop
     * Description: Selects a workshop from the available options.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    @When("the user selects a workshop")
    public void the_user_selects_a_workshop() {
        kidsWorkshpohPage.clickOnWorkshop();
	    kidsWorkshpohPage.clickOnSpaceOdessey();
    }
    
    /**
     * Method Name: the_user_selects_how_they_heard_about_the_workshop
     * Description: Selects how the user heard about the workshop.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    @When("the user selects how they heard about the workshop")
    public void the_user_selects_how_they_heard_about_the_workshop() {
        kidsWorkshpohPage.clickOnHowFound();
	    kidsWorkshpohPage.clickOnFriendsAndFamily();
    }
    
    /**
     * Method Name: the_user_clicks_on_the_register_button
     * Description: Submits the registration form by clicking the register button.
     * Author: Abinesh R
     * Parameters: None
     * Return Type: void
     */

    @Then("the user clicks on the register button")
    public void the_user_clicks_on_the_register_button() {
        kidsWorkshpohPage.clickOnResisterButton();
    }
}
