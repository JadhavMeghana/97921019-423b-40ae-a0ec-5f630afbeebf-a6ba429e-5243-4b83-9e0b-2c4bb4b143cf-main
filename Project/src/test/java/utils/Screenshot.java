package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import com.google.common.io.Files;

public class Screenshot extends Base {
    public static TakesScreenshot takeScreenshot;

	/*
	 * Method Name: captureScreenShot Author Name: Abhinav Description: This
	 * method captures a full-page screenshot and saves it with a timeStamped
	 * filename. Parameter: String fileName Return type: void
	 */
	public static void captureScreenShot(String fileName) {
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String name = fileName + timestamp + ".png";
		takeScreenshot = (TakesScreenshot) driver;
		File sourceFile = takeScreenshot.getScreenshotAs(OutputType.FILE);
		File screenshotsDir = new File(System.getProperty("user.dir") + "/screenshots");
		if (!screenshotsDir.exists()) {
			screenshotsDir.mkdirs();
		}
		File target = new File(screenshotsDir, name);
		try {
			Files.copy(sourceFile, target);
		} catch (IOException e) {
			LoggerHandling.info("Screenshot Capture Failed");
		}
	}

	/*
	 * Method Name: captureByWebELement Author Name: Abhinav Description: This
	 * method captures a screenshot of a specific WebElement and saves it with a
	 * timeStamped filename. Parameter: String fileName, WebElement element Return
	 * type: void
	 */
	public static void captureByWebELementUsingLocator(String fileName, WebElement element) {
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String name = fileName + timestamp + ".png";
		takeScreenshot = (TakesScreenshot) driver;
		File sourceFile = element.getScreenshotAs(OutputType.FILE);
		File screenshotsDir = new File(System.getProperty("user.dir") + "/screenshots");
		if (!screenshotsDir.exists()) {
			screenshotsDir.mkdirs();
		}
		File target = new File(screenshotsDir, name);
		try {
			Files.copy(sourceFile, target);
		} catch (IOException e) {
			LoggerHandling.info("Screenshot Capturing By WebElement Failed");
		}
	}

	/*
	 * Method Name: captureByHighlight Author Name: Abhinav Description: This
	 * method highlights a WebElement and captures a screenshot with a timestamped
	 * filename. Parameter: String fileName, WebElement element Return type: void
	 */
	public static void captureByHighlightOfElement(String fileName, WebElement element) {
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String name = fileName + timestamp + ".png";
		takeScreenshot = (TakesScreenshot) driver;
		JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;
		javascriptExecutor.executeScript("arguments[0].style.border='3px dotted red'", element);
		File sourceFile = takeScreenshot.getScreenshotAs(OutputType.FILE);
		File screenshotsDir = new File(System.getProperty("user.dir") + "/screenshots");
		if (!screenshotsDir.exists()) {
			screenshotsDir.mkdirs();
		}
		File target = new File(screenshotsDir, name);
		try {
			Files.copy(sourceFile, target);
		} catch (IOException e) {
			LoggerHandling.info("Highlight Screenshot Capturing By Element Failed");
		}
	}
}
