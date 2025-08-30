package dynamic_UnOrderedList;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UnorderedListRedBus {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.redbus.in/");
	dr.manage().window().maximize();
	
//	dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	Thread.sleep(2000);	
	
	dr.findElement(By.id("src")).sendKeys("pune");
	Thread.sleep(2000);	
//	List<WebElement> listOptions= dr.findElements(By.xpath("//ul[contains(@class,'sc-dnqmqq')]"));
	
//	List<WebElement> listOptions = dr.findElements(By.xpath("//ul[@class='sc-dnqmqq dZhbJF']/li"));  // With this xpath it is fetching both values present inside every li.	
	List<WebElement> listOptions = dr.findElements(By.xpath("//ul[@class='sc-dnqmqq dZhbJF']/li/div/text[1]"));  //With this xPath it will print only the value present in fist text tag in every li.
	
	Iterator<WebElement> it =listOptions.iterator();
	while(it.hasNext()) {
		System.out.println(it.next().getText());
	}
	
	String expectedLocation = "Railway Station";
	
	for(WebElement el : listOptions) {
		String actualLocation = el.getText();
		if(expectedLocation.equalsIgnoreCase(actualLocation)) {
			el.click();
			break;
		}
		//If we are targetting only li by xPath then we need contains method.
//		if(actualLocation.contains(expectedLocation)) {
//			el.click();
//			break;
//		}
	}
}
}
