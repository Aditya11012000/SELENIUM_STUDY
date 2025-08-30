package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://workspace.google.com/products/docs/");
		Thread.sleep(2000);
WebElement el = dr.findElement(By.xpath("//span[text()='right click me']"));
//	WebElement el2 = dr.findElement(By.xpath("(//summary[@data-g-action='products'])[1]"));
	Actions act = new Actions(dr); 
	
	act.contextClick(el).perform();
	 
	 
}
}
