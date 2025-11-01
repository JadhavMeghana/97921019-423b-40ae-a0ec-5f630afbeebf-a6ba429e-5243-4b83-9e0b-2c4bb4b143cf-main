package uistore;

import org.openqa.selenium.By;

public class KidsWorkshopPageLocators {
    public static By registerNow=By.xpath("//button[text()='Register Now']");
    public static By firstName=By.xpath("//input[@placeholder='Parent / Guardian First Name']");
    public static By lastName=By.xpath("//input[@placeholder='Parent / Guardian Last Name']");
    public static By email=By.xpath("//input[@placeholder='johndoe@john.doe']");
    public static By workshop=By.xpath("(//span[text()='Select an Option'])[1]");
    public static By spaceOdessey=By.xpath("//li[contains(@id,'[object Object]')]");
    public static By howFound=By.xpath("//span[text()='Select an Option']");
    public static By friendsAndFamily=By.xpath("//li[contains(@id,'Friend / Family Member')]");
    public static By registerButton=By.xpath("//button[text()='Register']");
}
