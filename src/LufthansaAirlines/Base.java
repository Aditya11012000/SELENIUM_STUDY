package LufthansaAirlines;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

public class Base {
	WebDriver driver ;
	
public void launchBrowser() throws InterruptedException{
	driver = new ChromeDriver();
	driver.get("https://www.lufthansa.com/in/en/homepage");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	driver.findElement(By.xpath("//button[@id='cm-acceptAll']")).click();
Reporter.log("Popup handled",true);
}
	
}
