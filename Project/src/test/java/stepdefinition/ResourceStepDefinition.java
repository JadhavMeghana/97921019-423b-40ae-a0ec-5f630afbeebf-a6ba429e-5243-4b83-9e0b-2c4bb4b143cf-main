package stepdefinition;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomeDepotHomePage;
import uistore.HomeDepotHomePageLocator;
import utils.Base;

public class ResourceStepDefinition extends Base{
    public ExtentTest extentTest = Hooks.report.createTest("resources");
    HomeDepotHomePage homeDepotHomePage = new HomeDepotHomePage(driver, extentTest);
    HomeDepotHomePageLocator homeDepotHomePageLocator = new HomeDepotHomePageLocator();

    @When("The user clicks on th {string}")
    public void the_user_clicks_on_the(String string) {
        homeDepotHomePage.clickOnFooterElement(homeDepotHomePageLocator.resourcesLocators.get(string));
    }
    @Then("The page url should be {string}")
    public void the_page_url_should_be(String string) {
        homeDepotHomePage.verifyUrlContains(string);
    }
}
