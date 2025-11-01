package utils;

import java.time.Duration;
import java.util.Set;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverHelper {
    private WebDriver driver;
    private WebDriverWait wait;

    /**
     * Constructor for WebDriverHelper
     * parameters driver WebDriver instance
     * parameters timeoutSeconds Explicit wait timeout in seconds
     * return type void
     */
    public WebDriverHelper(WebDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    /**
        * Method Name: clickOnElement
        * Description: Clicks on the given element after waiting for it to be clickable
        * Author: Abinesh R
        * parameters locator By locator of element
        * return type void
        */
    public void clickOnElement(By locator) {
    try {
    	wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    } catch (Exception e) {
    	e.printStackTrace();
    	}
    }



    /**
    * Method Name: hoverOnElement
    * Description: Moves mouse pointer to the given element (hover)
    * Author: Abinesh R
    * parameters locator By locator of element to hover
    * return type void
    */
    public void hoverOnElement(By locator) {
    try {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    	Actions actions = new Actions(driver);
    	actions.moveToElement(driver.findElement(locator)).perform();
    } catch (Exception e) {
    	e.printStackTrace();
    	}
    }

    /**
     * Method Name: jsScrollToElement
     * Description: Scrolls the page to bring the element into view using JavaScript
     * Author: Abinesh R
     * parameters locator By locator of element to scroll to
     * return type void
     */
    public void jsScrollToElement(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: switchToWindowByIndex
     * Description: Switches to the window/tab at the given index
     * Author: Abinesh R
     * parameters index Index of window to switch to (starting from 0)
     * return type void
     */
    public void switchToWindowByIndex(int index) {
        try {
            Set<String> windowHandles = driver.getWindowHandles();
            String[] handlesArray = windowHandles.toArray(new String[0]);
            if (index < 0 || index >= handlesArray.length) {
                throw new IllegalArgumentException("Invalid window index: " + index);
            }
            driver.switchTo().window(handlesArray[index]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: switchToFrame
     * Description: Switches the driver's context to the specified frame element
     * Author: Abinesh R
     * parameters locator By locator of frame element
     * return type void
     */
    public void switchToFrame(By locator) {
        try {
            WebElement frameElement = driver.findElement(locator);
            driver.switchTo().frame(frameElement);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: selectDropdownByVisibleText
     * Description: Selects an option in a dropdown by its visible text
     * Author: Abinesh R
     * parameters locator By locator of select element
     * parameters text Visible text to select
     * return type void
     */
    public void selectDropdownByVisibleText(By locator, String text) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            Select dropdown = new Select(driver.findElement(locator));
            dropdown.selectByVisibleText(text);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: getText
     * Description: Returns the text content of the specified element
     * Author: Abinesh R
     * parameters locator By locator of element
     * return type String: the element's text, or null if exception
     */
    public String getText(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return driver.findElement(locator).getText();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Method Name: assertText
     * Description: Asserts that the element text matches expected text
     * Author: Abinesh R
     * parameters locator By locator of element
     * parameters expectedText Expected text to compare
     * return type void
     */
    public void assertText(By locator, String expectedText) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            String actualText = driver.findElement(locator).getText();
            Assert.assertEquals(actualText, expectedText);
        } catch (Exception e) {
            System.out.println("Not verified");
            e.printStackTrace();
        }
    }

    /**
     * Method Name: assertPageTitle
     * Description: Asserts that the current window's page title matches the expected title
     * Author: Abinesh R
     * parameters expectedTitle Expected page title
     * return type void
     */
    public void assertPageTitle(String expectedTitle) {
        try {
            String actualTitle = driver.getTitle();
            Assert.assertEquals(actualTitle, expectedTitle);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: waitForElementVisible
     * Description: Waits until element is visible on the page
     * Author: Abinesh R
     * parameters locator By locator of element
     * return type WebElement Visible WebElement object, or null if exception
     */
    public WebElement waitForElementVisible(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Method Name: waitForElementClickable
     * Description: Waits until element is clickable
     * Author: Abinesh R
     * parameters locator By locator of element
     * return type WebElement Clickable WebElement object, or null if exception
     */
    public WebElement waitForElementClickable(By locator) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Method Name: switchWindow
     * Description: Clicks on the given element and switches to the new window that opens
     * Author: Abinesh R
     * Parameters: locator - By locator of the element to click
     * Return Type: void
     */
    public void switchWindow(By locator) {
        try {
            String parentWindow = driver.getWindowHandle();
            driver.findElement(locator).click();
            Set<String> allWindows = driver.getWindowHandles();

            for (String window : allWindows) {
                if (!window.equals(parentWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: sendData
     * Description: Clears and sends data to the given input field
     * Author: Abinesh R
     * Parameters: locator - By locator of the input field, data - String to send
     * Return Type: void
     */
    public void sendData(By locator, String data) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            WebElement element = driver.findElement(locator);
            element.clear();
            element.sendKeys(data);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: jsClick
     * Description: Clicks on the given element using JavaScript
     * Author: Abinesh R
     * Parameters: locator - By locator of the element
     * Return Type: void
     */
    public void jsClick(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            wait.until(ExpectedConditions.elementToBeClickable(locator));
            WebElement element = driver.findElement(locator);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: enterAction
     * Description: Sends the Enter key to the given element
     * Author: Abinesh R
     * Parameters: locator - By locator of the element
     * Return Type: void
     */
    public void enterAction(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            WebElement element = driver.findElement(locator);
            element.sendKeys(Keys.ENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Method Name: verifyWholeUrl
     * Description: verifies the whole url of the page
     * Author: Abinesh R
     * Parameters: Strind expected url
     * Return Type: void
     */
    public void verifyWholeUrl(String expectedUrl){
        try {
            String currentUrl=driver.getCurrentUrl();
            Assert.assertEquals(currentUrl, expectedUrl);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Method Name: verifyUrlontains
     * Description: verifies the url contains a specified text
     * Author: Abinesh R
     * Parameters: String contains the url 
     * Return Type: void
     */
    public void verifyUrlContains(String expectedUrl){
        try {
            String currentUrl=driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains(expectedUrl));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Method Name: scrollByPixel
     * Description: scroll according to the specifed co ordinates.
     * Author: Abinesh R
     * Parameters: x and y co-ordinates
     * Return Type: void
     */
    public void scrollByPixel(int x,int y){
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollBy("+x+","+y+");");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Method Name: navigateToPreviousPage
     * Description: It will navigate to the previous page.
     * Author: Abinesh R
     * Parameters: none
     * Return Type: void
     */
    public void navigateToPreviousPage(){
        try {
            driver.navigate().back();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: scrollToFooter
     * Description: It will scroll to footer
     * Author: Krishna
     * Parameters: none
     * Return Type: void
     */
    public void scrollToFooter(){
        try {
            JavascriptExecutor js = (JavascriptExecutor)driver;
            js.executeScript("window.scrollBy(0,document.body.scrollHeight);");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
    public void assertTextConatins(By locator, String expectedText) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            String actualText = driver.findElement(locator).getText();
            Assert.assertTrue(actualText.contains(expectedText));
        } catch (Exception e) {
            System.out.println("Not verified");
            e.printStackTrace();
        }
    }
}
