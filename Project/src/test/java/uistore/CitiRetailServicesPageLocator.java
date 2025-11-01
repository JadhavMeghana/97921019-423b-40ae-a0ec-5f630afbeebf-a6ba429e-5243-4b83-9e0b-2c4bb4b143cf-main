package uistore;

import org.openqa.selenium.By;

public class CitiRetailServicesPageLocator {
    public static By firstName = By.xpath("//input[@id='cui_first_name']");
    public static By lastName = By.xpath("//input[@id='cui_last_name']");
    public static By emailAddress = By.xpath("//input[@id='cui_email_address']");
    public static By phoneNumber = By.xpath("//input[@id='cui_phone_number']");
    public static By continu = By.xpath("//button[@id='nextContactInfo']");

    public static By streetAddress = By.xpath("//input[@id='cui_street_address']");
    public static By city = By.xpath("//input[@id='cui_city']");
    public static By state = By.xpath("//select[@id='cui_state']");
    public static By zipCode = By.xpath("//input[@id='cui_zip_code']");
    public static By continu1 = By.xpath("//button[@id='nextReviewInfo']");

    public static By residenceStatus = By.xpath("//select[@id='cui_residence_status']");
    public static By monthlyHousingPayment = By.xpath("//input[@id='cui_monthly_payment']");
    public static By totalAnnualNetIncome = By.xpath("//input[@id='cui_annual_income']");
}
