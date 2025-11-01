package uistore;

import org.openqa.selenium.By;

public class CreditCenterPageLocator {
    public static By orderCancellation = By.xpath("//a[text()='Order Cancellation']");
    public static By text = By.xpath("//h1[text()='Credit Card Services']");
    public static By applyNow = By.xpath("//a[contains(@href,'https://www.homedepot.com/myaccount/savecardtoprofile?') and @data-contentful-entry-id='7tbGlfO7bzloNuVKlpBOvL']");
}
