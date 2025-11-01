package uistore;

import java.util.HashMap;

import org.openqa.selenium.By;

public class InstallationServicesPageLocator {
    public static By homeServices=By.xpath("//h1[text()='Home Services']");
    public static HashMap<String,By> serviceCategory=new HashMap<>();
    public static By flooring=By.xpath("//a[text()=' Flooring ']");
    public static By bathroom=By.xpath("//a[text()=' Bathroom ']");
    public static By doorsWindows=By.xpath("//a[text()=' Doors & Windows ']");
    public static By heatingCooling=By.xpath("//a[text()=' Heating & Cooling ']");
    public InstallationServicesPageLocator(){
        serviceCategory.put("Flooring", flooring);
        serviceCategory.put("Bathroom", bathroom);
        serviceCategory.put("Doors & Windows", doorsWindows);
        serviceCategory.put("Heating & Cooling", heatingCooling);
    }
    
}