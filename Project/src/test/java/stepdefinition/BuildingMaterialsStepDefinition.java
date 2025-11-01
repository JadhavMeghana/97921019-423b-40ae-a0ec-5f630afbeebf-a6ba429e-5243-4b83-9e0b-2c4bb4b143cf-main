package stepdefinition;

import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BuildingMaterialsPage;
import pages.HomeDepotHomePage;
import uistore.BuildingMaterialsPageLocator;
import utils.Base;

/**
 * Class Name: BuildingMaterialsStepDefinition
 * Author: Krishna
 * Description: Step definition class for Building Materials feature.
 *              Handles user interactions and validations using Cucumber steps.
 */
public class BuildingMaterialsStepDefinition extends Base {

    // Creating a test instance for reporting
    public ExtentTest extentTest = Hooks.report.createTest("BuildingMaterials");

    // Page object and locator initialization
    HomeDepotHomePage homeDepotHomePage = new HomeDepotHomePage(driver, extentTest);
    BuildingMaterialsPage buildingMaterialsPage = new BuildingMaterialsPage(driver, extentTest);
    BuildingMaterialsPageLocator buildingMaterialsPageLocator = new BuildingMaterialsPageLocator();

    /**
     * Step Definition: Clicks on the 'Building Materials' section from the homepage
     */
    @Given("The user clicks on Building Materials")
    public void the_user_clicks_on_building_materials() {
        homeDepotHomePage.clickOnBuildingMaterials();
    }

    /**
     * Step Definition: Verifies the label text on the Building Materials page
     * @param string - The expected label text
     */
    @Then("verify the label {string}")
    public void verify_the_label(String string) {
        homeDepotHomePage.verifyLabel(string);
    }

    /**
     * Step Definition: Clicks on a specific material link from the Building Materials page
     * @param string - The key representing the material link
     */
    @When("The user clicks on {string}")
    public void the_user_clicks_on(String string) {
        buildingMaterialsPage.clickOnLink(BuildingMaterialsPageLocator.materialsLocator.get(string));
    }

    /**
     * Step Definition: Verifies that the page title contains the expected string
     * @param string - The expected title substring
     */
    @Then("The page title should be {string}")
    public void the_page_title_should_be(String string) {
        buildingMaterialsPage.verifyUrlContaining(string);
    }
}
