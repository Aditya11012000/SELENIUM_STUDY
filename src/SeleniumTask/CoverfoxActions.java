package SeleniumTask;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;

public class CoverfoxActions {
public static void main(String[] args) throws InterruptedException {
	ChromeOptions opt = new ChromeOptions();
	opt.addArguments("disable-notifications");
	opt.addArguments("start-maximized");
	
	WebDriver driver = new ChromeDriver(opt);
	driver.get("https://www.coverfox.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	driver.findElement(By.xpath("//div[text()='Male']")).click();
	Thread.sleep(3);
//	driver.findElement(By.xpath("//button[contains(@title,'Started')]")).click();
	driver.findElement(By.xpath("//div[text()=' Next ']")).click();
	Thread.sleep(2000);
	WebElement el = driver.findElement(By.xpath("//select[@id='Age-You']"));
	Select sel= new Select(el);
	el.click();
	sel.selectByContainsVisibleText(" 25 years ");
	Thread.sleep(1000);
	driver.findElement(By.className("next-btn")).click();
	Thread.sleep(1000);
	driver.findElement(By.xpath("//input[@class='mp-input-text']")).sendKeys("444101");
	Thread.sleep(1000);
	driver.findElement(By.id("want-expert")).sendKeys("8888888888");
	Thread.sleep(1000);
	driver.findElement(By.className("next-btn")).click();
	Thread.sleep(3000);
	String text = driver.findElement(By.xpath("//div[contains(text(),'Health Insurance Plans')]")).getText();
	String [] arr=text.split(" ");
	 String noOfPlans = arr[0];
	 System.out.println(noOfPlans);
//	 int plans=Integer.valueOf(noOfPlans);
	 int plans = Integer.parseInt(noOfPlans);
	 Thread.sleep(1000);
	 
	 List<WebElement> visiblePlans = driver.findElements(By.id("plans-list"));
//	 System.out.println(visiblePlans.size());
	 int totalVisiblePlans=visiblePlans.size();
	 if(plans==totalVisiblePlans) {
		 System.out.println("Test case has passed.");
	 }
	 else {
		 System.out.println("Test case has failed.");
	 }
	 
	 
	
	
	
	
	
	
}
}
