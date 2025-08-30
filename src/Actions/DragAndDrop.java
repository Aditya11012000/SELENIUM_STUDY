package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://demo.guru99.com/test/drag_drop.html");
	dr.manage().window().maximize();
	Thread.sleep(2000);
	Actions act = new Actions(dr);
	
	WebElement src= dr.findElement(By.xpath("//a[text()=' 5000 ']"));
	WebElement dest = dr.findElement(By.xpath("(//li[@class='placeholder'])[2]"));
	
	act.dragAndDrop(src, dest).perform();
}
}
