

package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.discoveryplus.in/home");
//	Thread.sleep(10000);
	dr.manage().window().maximize();

	//It ill click on element just after the page load and release the remaining time.
//	dr.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));  
	     dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	dr.findElement(By.xpath("(//h6[text()='Sign In'])[2]")).click();
	
}
}
