package uistore;

import java.util.HashMap;

import org.openqa.selenium.By;

public class HomeDepotHomePageLocator {
    public HashMap<String, By> aboutUsLocators = new HashMap<>();
    public HashMap<String, By> resourcesLocators = new HashMap<>();
    public static HashMap<String, By> footerLocators = new HashMap<>();
    public static By SpecialsOffers = By.xpath("//a[text()='Specials & Offers' and @title='Specials & Offers']");
    public static By Military= By.xpath("//a[text()='Military Discount Benefit' and @title='Military Discount Benefit']");
    public static By DIYprojects= By.xpath("//a[text()='DIY Projects & Ideas' and @title='DIY Projects & Ideas']");
    public static By Truckandtool = By.xpath("//a[text()='Truck & Tool Rental' and @title='Truck & Tool Rental']");
    public static By Installation = By.xpath("//a[text()='Installation & Services' and @title='Installation & Services']");
    public static By MovingSupplies= By.xpath("//a[text()='Moving Supplies & Rentals' and @title='Moving Supplies & Rentals']");
    public static By ProtectionPlans= By.xpath("//a[text()='Protection Plans' and @title='Protection Plans']");
    public static By RebateCenter= By.xpath("//a[text()='Rebate Center' and @title='Rebate Center']");
    public static By GiftCards= By.xpath("//a[text()='Gift Cards' and @title='Gift Cards']");

    public static By carrers = By.xpath("//a[text()='Careers' and @title='Careers']");
    public static By Corporate = By.xpath("//a[text()='Corporate Information' and @title='Corporate Information']");
    public static By DigitalNews= By.xpath("//a[text()='Digital Newsroom' and @title='Digital Newsroom']");
    public static By HomeDepotF= By.xpath("//a[text()='Home Depot Foundation' and @title='Home Depot Foundation']"); 
    public static By Investorrelation= By.xpath("//a[text()='Investor Relations' and @title='Investor Relations']"); 
    public static By Government= By.xpath("//a[text()='Government Customers' and @title='Government Customers']"); 
    public static By Suppliers= By.xpath("//a[text()='Suppliers & Providers' and @title='Suppliers & Providers']"); 
    public static By Affiliate= By.xpath("//a[text()='Affiliate Program' and @title='Affiliate Program']"); 
    public static By EcoActions= By.xpath("//a[text()='Eco Actions' and @title='Eco Actions']"); 




    public HomeDepotHomePageLocator(){
        aboutUsLocators.put("careers", carrers);
        aboutUsLocators.put("corporate", Corporate);
        aboutUsLocators.put("digital", DigitalNews);
        aboutUsLocators.put("foundation", HomeDepotF);
        aboutUsLocators.put("investor", Investorrelation);
        aboutUsLocators.put("government", Government);
        aboutUsLocators.put("suppliers", Suppliers);
        aboutUsLocators.put("affiliate", Affiliate);
        aboutUsLocators.put("ecoActions", EcoActions);

        resourcesLocators.put("specials", SpecialsOffers);
        resourcesLocators.put("military", Military);
        resourcesLocators.put("diyProjects", DIYprojects);
        resourcesLocators.put("truck", Truckandtool);
        resourcesLocators.put("installation", Installation);
        resourcesLocators.put("moving", MovingSupplies);
        resourcesLocators.put("protection", ProtectionPlans);
        resourcesLocators.put("rebate", RebateCenter);
        resourcesLocators.put("giftCards", GiftCards);

        footerLocators.put("storeLocator", storeLocator);
        footerLocators.put("privacy", privacyAndSecurity);
        footerLocators.put("preference", myPreferenceCentre);
        footerLocators.put("sitemap", siteMap);
        footerLocators.put("storeDirectory", storeDirectoryLink);
        footerLocators.put("terms", terms);
    }

    public static By services = By.xpath("(//div[@class='sui-min-fit sui-mt-0 sui-w-full'])[8]");
    public static By servicesLabel = By.xpath("//p[text()='Services']");
    public static By installationServices = By.xpath("//span[text()='Installation & Services']");
    public static By viewAllServices = By.xpath("//span[text()='View All Installation & Services']");
    public static By shopAll = By.xpath("(//div[@class='sui-min-fit sui-mt-0 sui-w-full'])[7]");
    public static By savings = By.xpath("//span[text()='Savings']");
    public static By allSavings = By.xpath("//span[text()='Shop All Savings']");
    public static By shopByDepartment = By.xpath("//span[text()='Shop By Department']");
    public static By appliances = By.xpath("//span[text()='Appliances']");
    public static By allAppliances = By.xpath("//span[text()='Shop All Appliances']");
    public static By searchBar = By.id("typeahead-search-field-input");
    public static By searchIcon = By.id("typeahead-search-icon-button");
    public static By DIY = By.xpath("//p[text()='DIY']");
    public static By freeWorkshops = By.xpath("//span[text()='Free Workshops']");
    public static By kidsworkshop = By.xpath("//span[text()='Kids Workshops']");
    
    // testcase-9
    public static By buildingMaterials = By.xpath("//div[text() = 'Building Materials']");

    // testcase-10
    public static By storeLocator = By.xpath("//a[text() = 'Store Locator']");
    public static By privacyAndSecurity = By.xpath("//a[text() = 'Privacy & Security Statement']");
    public static By myPreferenceCentre = By.xpath("//a[text() = 'My Preference Center' and @class = 'sui-ml-1 md:sui-underline']");
    public static By siteMap = By.xpath("//a[text() = 'Site Map' and @class = 'sui-hidden md:sui-block sui-ml-1 md:sui-underline']");
    public static By storeDirectoryLink = By.xpath("//a[@title = 'Store Directory']");
    public static By terms = By.xpath("//a[text() = 'Terms' and @class = 'sui-ml-1 md:sui-underline']");

    public static By checkOrderStatus = By.xpath("//a[text()='Check Order Status']");
    public static By creditOffers = By.xpath("//a[text()='Credit Offers']");
    
}
