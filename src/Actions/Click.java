package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Click {
	 
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.flipkart.com/");
	dr.manage().window().maximize();
	Thread.sleep(2000);
	WebElement el= dr.findElement(By.xpath("(//a[@title='Cart'])[2]"));
	
	Actions act = new Actions(dr);
	
	   act.click(el).perform();
}
}
