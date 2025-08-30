package Naukri;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

public class Base {
	 static WebDriver driver;
	
public void openBrowser() throws IOException {
	driver = new ChromeDriver();
	driver.get(Utility.readDataFromFile("url"));
//	driver.get(url);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));
	Reporter.log("Opened naukri.com portal.",true);
}
	
}
