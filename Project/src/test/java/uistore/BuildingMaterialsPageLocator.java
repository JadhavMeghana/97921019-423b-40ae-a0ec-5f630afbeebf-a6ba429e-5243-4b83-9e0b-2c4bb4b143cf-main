package uistore;

import java.util.HashMap;

import org.openqa.selenium.By;

public class BuildingMaterialsPageLocator {
    public static HashMap<String, By> materialsLocator = new HashMap<>();
    
    public static By buildingMaterialLabels = By.xpath("//h1[text() = 'Building Materials']");
    public static By concrete = By.xpath("//*[@id='SideNavigation-1-7qa12XmqYBro87d3eevoHp']/ul/li[2]/p/a"); 
    public static By decking = By.xpath("//a[text() = 'Decking']"); 
    public static By insulation = By.xpath("//a[text() = 'Insulation']");
    public static By drywall = By.xpath("//a[text() = 'Drywall']");

    public BuildingMaterialsPageLocator() {
        materialsLocator.put("BuildingMaterialLabels", buildingMaterialLabels);
        materialsLocator.put("Concrete", concrete);
        materialsLocator.put("Decking", decking);
        materialsLocator.put("Insulation", insulation);
        materialsLocator.put("Drywall", drywall);
    }
}


