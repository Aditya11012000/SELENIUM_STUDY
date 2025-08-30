package IFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import MethodStudy.webDriverMethods;

public class Test2 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/");
	//driver.switchTo().parentFrame();
	Thread.sleep(1000);
	
	
	//driver.switchTo().frame("aswift_1");
	driver.findElement(By.xpath("//li[@id='iFrame']")).click();
	
	//WebElement iframe = driver.findElement(By.cssSelector("iframe[src*='training']"));
			//driver.switchTo().frame(iframe);
	//driver.switchTo().frame(3);
//	driver.findElement(By.xpath("//div[text()='iFrame']")).click();
//  String text = driver.findElement(By.xpath("//div[text()='contact@globalsqa.com']")).getText();
//		
//   System.out.println(text);
  // Thread.sleep(1000);
   
  // driver.findElement(By.cssSelector("span#portfolio_filter")).click();
	
	//System.out.println(Text1);
}
}
