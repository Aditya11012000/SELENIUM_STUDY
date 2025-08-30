package MethodStudy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class webDriverMethods {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver dr= new ChromeDriver();
	
	dr.get("https://www.facebook.com/login/?next=https%3A%2F%2Fwww."
			+ "facebook.com%2F");
	
	Thread.sleep(2000);
//	dr.close();
//	dr.quit();
	dr.manage().window().maximize();
//	Thread.sleep(2000);
//	dr.manage().window().minimize();
	Thread.sleep(1000);
	dr.navigate().to("https://www.redbus.in/");
	Thread.sleep(2000);
	dr.navigate().back();
	Thread.sleep(2000);
	dr.navigate().forward();
	Thread.sleep(2000);
	dr.navigate().refresh();
	
	String str=dr.getCurrentUrl();
	System.out.println(str);
	
	String title = dr.getTitle();
	System.out.println(title);
	
}
}
