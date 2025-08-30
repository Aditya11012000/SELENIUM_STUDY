package amricanAirlinesByTestng;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class Utility {
	
	public static void saveScreenshot(WebDriver dr) throws IOException {
		File src = ((TakesScreenshot)dr).getScreenshotAs(OutputType.FILE);
		String ssName = RandomString.make(4);
		File destination = new File("C:\\ADITYA_SOFTWARE_TESTING\\JAVA\\Selenium\\src\\Screenshots\\"+ssName+".png");
		FileHandler.copy(src, destination);
	}
	
	public static void scrollPage(WebDriver driver) {
		JavascriptExecutor js= ((JavascriptExecutor)driver);
		js.executeScript("window.scrollBy(500,500)");
	}
	
}
