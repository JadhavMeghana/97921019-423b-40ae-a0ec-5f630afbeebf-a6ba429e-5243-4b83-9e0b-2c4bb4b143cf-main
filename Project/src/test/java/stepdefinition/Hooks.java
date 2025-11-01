package stepdefinition;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import utils.Base;
import utils.ReportGenerator;

/**
 * Class Name: Hooks
 * Author: Krishna
 * Description: This class contains Cucumber hook methods for setting up and tearing down
 *              the test environment. It also handles report generation using ExtentReports.
 */
public class Hooks extends Base {
    public static ExtentReports report;
    public static ExtentTest test;

    /**
     * Method Name: create
     * Author: Krishna
     * Description: Initializes the ExtentReports instance before all test scenarios
     * Return Type: void
     * Parameters: None
     */
    @BeforeAll
    public static void create() {
        report = ReportGenerator.createReports("HOMEDEPOT_Report");
    }

    /**
     * Method Name: open
     * Author: Krishna
     * Description: Launches the browser before each test scenario
     * Return Type: void
     * Parameters: None
     */
    @Before
    public void open() {
        openBrowser();
    }

    /**
     * Method Name: close
     * Author: Krishna
     * Description: Closes the browser after each test scenario
     * Return Type: void
     * Parameters: None
     */
    @After
    public void close() {
        driver.quit();
    }

    /**
     * Method Name: flush
     * Author: Krishna
     * Description: Flushes the ExtentReports instance after all test scenarios
     * Return Type: void
     * Parameters: None
     */
    @AfterAll
    public static void flush() {
        report.flush();
    }
}
