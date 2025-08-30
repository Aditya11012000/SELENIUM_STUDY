package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.discoveryplus.in/home");
		dr.manage().window().maximize();
 //		WebElement el = dr.findElement(By.xpath("(//h6[text()='Buy Plan'])[2]"));  // We can not store element first before it gets loaded on the page.
		WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(40));
		wt.until(ExpectedConditions.elementToBeClickable(By.xpath("(//h6[text()='Buy Plan'])[2]")));
		dr.findElement(By.xpath("(//h6[text()='Buy Plan'])[2]")).click();
  
	}

}
