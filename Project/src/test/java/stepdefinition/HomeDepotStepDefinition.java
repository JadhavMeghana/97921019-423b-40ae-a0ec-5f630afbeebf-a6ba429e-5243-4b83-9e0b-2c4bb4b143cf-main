package stepdefinition;

import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomeDepotHomePage;
import uistore.HomeDepotHomePageLocator;
import utils.Base;
import utils.ReportGenerator;

/**
 * Class Name: HomeDepotStepDefinition
 * Author: Krishna
 * Description: Step definition class for Home Depot footer section feature.
 *              Handles user interactions and validations using Cucumber steps.
 */
public class HomeDepotStepDefinition extends Base {

    // Creating a test instance for reporting
    public static ExtentTest extentTest = Hooks.report.createTest("footersection");

    // Page object and locator initialization
    HomeDepotHomePage homeDepotHomePage = new HomeDepotHomePage(driver, extentTest);
    HomeDepotHomePageLocator homeDepotHomePageLocator = new HomeDepotHomePageLocator();

    /**
     * Step Definition: Clicks on a footer link based on the provided string key
     * string - The key representing the footer link
     */
    @When("The user clicks on the {string}")
    public void the_user_clicks_on_the(String string) {
        homeDepotHomePage.clickOnLink(HomeDepotHomePageLocator.footerLocators.get(string));
    }

    /**
     * Step Definition: Verifies the label text on the resulting page
     * string - The expected label text
     */
    @Then("verify the label be {string}")
    public void verify_the_label_be(String string) {
        homeDepotHomePage.verifyLabel(string);
    }

    /**
     * Step Definition: Clicks on a footer category link based on the provided string key
     * string - The key representing the footer category
     */
    @When("The user clicks on the cat {string}")
    public void the_user_clicks_on_the_cat(String string) {
        homeDepotHomePage.clickOnLink(HomeDepotHomePageLocator.footerLocators.get(string));
    }

    /**
     * Step Definition: Verifies the current URL matches the expected URL
     * string - The expected URL
     */
    @Then("verify the url be {string}")
    public void verify_the_url_be(String string) {
        homeDepotHomePage.verifyUrl(string);
    }

    // Static block to attach a screenshot to the report
    static {
        ReportGenerator.attachScreenshotToReport("store_directory", extentTest, "store_directory");
    }
}
