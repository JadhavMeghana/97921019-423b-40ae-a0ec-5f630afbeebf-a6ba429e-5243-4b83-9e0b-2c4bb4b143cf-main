package uistore;

import java.util.HashMap;

import org.openqa.selenium.By;

public class WrenchPageLocators {
    public static By wrenchLabel=By.xpath("//span[text()='wrench']");
    public static By category=By.xpath("//p[contains(@class,'sui-font-regular') and text()='Category']");

    public static HashMap<String,By> wrenchPageCategories=new HashMap<>();
    public static By ratchetingWrenches=By.xpath("//span[text()='Ratcheting Wrenches']");
    public static By adjustableWrenches=By.xpath("//span[text()='Adjustable Wrenches']");
    
    public WrenchPageLocators(){
        wrenchPageCategories.put("Ratcheting Wrenches",ratchetingWrenches);
        wrenchPageCategories.put("Adjustable Wrenches",adjustableWrenches);
    }
}
