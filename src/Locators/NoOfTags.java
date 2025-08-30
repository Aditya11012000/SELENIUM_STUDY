package Locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NoOfTags {
public static void main(String[] args) {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.flipkart.com/");
	dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	
	List<WebElement> h1= dr.findElements(By.tagName("h2"));
	
	for(WebElement el:h1) {
		System.out.println(el.getText());
	}
	
}
}
