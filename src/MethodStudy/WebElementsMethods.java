package MethodStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementsMethods {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.facebook.com/login/?next=https%3A%2F%2Fwww."
			+ "facebook.com%2F");
	Thread.sleep(2000);
	
	dr.manage().window().maximize();
	Thread.sleep(2000);
	
	//input[@id='email']
	dr.findElement(By.xpath("//input[@id='email']")).sendKeys("Velocity");
	
	Thread.sleep(2000);
	dr.findElement(By.xpath("//button[@id='loginbutton']")).click();
	
	
}
}
