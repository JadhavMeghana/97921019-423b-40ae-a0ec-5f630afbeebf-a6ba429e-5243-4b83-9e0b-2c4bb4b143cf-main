package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.events.WebDriverListener;

public class Base {
	public static FileInputStream file;
    public static Properties prop;
	public static WebDriver driver;
	public void openBrowser() {
		String pathToConfigFIle = System.getProperty("user.dir") + "/config/browser.properties";
        try {
            file = new FileInputStream(pathToConfigFIle);
            prop = new Properties();
            prop.load(file);

        } catch (FileNotFoundException e) {
            LoggerHandling.error("FileNotFoundException");

        } catch (IOException e) {
			LoggerHandling.error("IOException");
		}
		try {
            driver = new RemoteWebDriver(new URL(prop.getProperty("gridurl")), new ChromeOptions());
            driver.manage().window().maximize();
            driver.get(prop.getProperty("url"));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        } catch (MalformedURLException e) {
            LoggerHandling.error("MalformedURLException");
        }
        WebDriverListener listener = new EventHandler();
        driver = new EventFiringDecorator<>(listener).decorate(driver);
	}
}