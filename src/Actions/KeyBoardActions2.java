package Actions;

import java.time.temporal.ChronoField;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions2 {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.facebook.com/r.php?locale=en_GB&display=page"); 	
	dr.manage().window().maximize();
	Actions act = new Actions(dr);
	Thread.sleep(2000);
	dr.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Aditya");
	act.sendKeys(Keys.TAB).perform();
	dr.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Gothwad");
	act.sendKeys(Keys.TAB).perform();
	 
	
	
}
}
