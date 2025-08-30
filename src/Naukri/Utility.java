package Naukri;
import java.io.File;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;

public class Utility {
	
public static void saveScreenshot(WebDriver driver, String name) throws IOException {
	File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	File destination = new File("C:\\ADITYA_SOFTWARE_TESTING\\JAVA\\Selenium\\src\\Screenshots\\"+name+".png");
    FileHandler.copy(src, destination);
    Reporter.log("Screenshot has been saved.",true);
}

public static String readDataFromFile(String key) throws IOException {
	Properties prop= new Properties();
	//FileInputStream file= new FileInputStream("C:\\ADITYA_SOFTWARE_TESTING\\JAVA\\Selenium\\data.properties");
	String directory = System.getProperty("user.dir");
	FileInputStream file = new FileInputStream(directory+"\\data.properties");
	prop.load(file);
	String value= prop.getProperty(key);
	return value;
}

public static void scrollPage(WebDriver driver, WebElement element) {
	JavascriptExecutor js= ((JavascriptExecutor)driver);
//	js.executeScript("window.scrollBy(500,500)");
//	js.executeScript("arguments[0].scrollIntoView(true)", element);
	
//	js.executeScript("arguments[0].scrollLeft += 500;", element);
	
	Actions move = new Actions(driver);
 
	// Drag slider to the right by 100 pixels
	move.dragAndDropBy(element, 100,0).perform();
	
}
}

