package Actions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver dr = new ChromeDriver();
//	dr.get("https://demo.guru99.com/test/simple_context_menu.html");
	dr.get("https://workspace.google.com/products/docs/");
	dr.manage().window().maximize();
	Thread.sleep(3000);
	
//	WebElement el = dr.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
	WebElement el2= dr.findElement(By.xpath("(//div[@class='label-tracker'])[1]"));
	WebElement el3= dr.findElement(By.xpath("(//summary[@data-g-action='products'])[1]"));
	Actions act = new Actions(dr);
    act.doubleClick(el3).perform();
	Thread.sleep(2000);

//	Alert alt = dr.switchTo().alert();
//	alt.accept();
	
}
}
