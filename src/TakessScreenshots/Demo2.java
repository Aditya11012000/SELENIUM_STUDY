package TakessScreenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class Demo2 {
public static void main(String[] args) throws InterruptedException, IOException {  
	 WebDriver dr = new ChromeDriver();
	 dr.get("https://www.irctc.co.in/nget/train-search");
	 dr.manage().window().maximize();
	 Thread.sleep(1000);
	 File src = ((TakesScreenshot)dr).getScreenshotAs(OutputType.FILE);

	 //To generate the random characters
	 String random = RandomString.make(3);
//	  String random = RandomString.make();
	 System.out.println(random); 
	 File destination = new File("C:\\ADITYA_SOFTWARE_TESTING\\SeleniumScreenshots\\irctc1"+random+".jpg");
	 FileHandler.copy(src, destination);
		System.out.println( src.getAbsolutePath());
}
}  
