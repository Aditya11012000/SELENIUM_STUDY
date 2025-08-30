package synchronization;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FluentWaitDemo {
public static void main(String[] args) {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.discoveryplus.in/home");
	FluentWait<WebDriver> wt= new FluentWait<WebDriver>(dr).withTimeout(Duration.ofSeconds(60)).
			                                                                                                                    pollingEvery(Duration.ofSeconds(13)).
			                                                                                                                      ignoring(NoSuchElementException.class);
	
	wt.until(ExpectedConditions.elementToBeClickable(By.xpath("(//h6[text()='Buy Plan'])[2]")));
	
	dr.findElement(By.xpath("(//h6[text()='Buy Plan'])[2]")).click();

 
}
}
