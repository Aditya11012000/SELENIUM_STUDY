package TakessScreenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;


public class Demo1 {
public static void main(String[] args) throws InterruptedException, IOException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.facebook.com/");
	Thread.sleep(2000);
	File src = ((TakesScreenshot)dr).getScreenshotAs(OutputType.FILE);
   File destination = new File("C:\\ADITYA_SOFTWARE_TESTING\\SeleniumScreenshots\\src1.png");
   FileHandler.copy(src, destination);
   
   
}
}
