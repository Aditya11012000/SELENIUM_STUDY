package Locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NoOfLinks {

	public static void main(String[] args) {
		 
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.flipkart.com/");
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		List<WebElement> links= dr.findElements(By.tagName("a"));
		
		System.out.println(links.size());
		
		for(WebElement el:links) {
			System.out.println(el.getText());
		}
	}

}
