package stepdefinition;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomeDepotHomePage;
import uistore.HomeDepotHomePageLocator;
import utils.Base;

public class AboutUsStepDefinition extends Base{
    public ExtentTest extentTest = Hooks.report.createTest("aboutUs");
    HomeDepotHomePage homeDepotHomePage = new HomeDepotHomePage(driver, extentTest);
    HomeDepotHomePageLocator homeDepotHomePageLocator = new HomeDepotHomePageLocator();
    @When("The user clicks on the category {string}")
    public void the_user_clicks_on_the_category(String locator) {
        homeDepotHomePage.clickOnFooterElement(homeDepotHomePageLocator.aboutUsLocators.get(locator));
    }

    @Then("The page title should be as {string}")
    public void the_page_title_should_be_as(String url) {
        homeDepotHomePage.verifyUrl(url);
    }
}
