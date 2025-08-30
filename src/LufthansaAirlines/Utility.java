package LufthansaAirlines;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class Utility {

	public static void saveScreenshots(WebDriver dr,String name) throws IOException {
		File src = ((TakesScreenshot)dr).getScreenshotAs(OutputType.FILE);
		 File dest = new File("C:\\ADITYA_SOFTWARE_TESTING\\JAVA\\Selenium\\src\\Screenshots\\"+name+".png");
		 FileHandler.copy(src, dest);
	}
	
	public static void scroll(WebDriver dr, WebElement element) {
		JavascriptExecutor js = ((JavascriptExecutor)dr);
		js.executeScript("arguments[0].scrollIntoView(true)", element);
	}
	
}
