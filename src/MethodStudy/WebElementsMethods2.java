package MethodStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementsMethods2 {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	
	dr.get("https://www.facebook.com/login.php/");
	dr.manage().window().maximize();
	Thread.sleep(2000);
	dr.findElement(By.xpath("//input[@id='email']")).sendKeys("adi@gmail.com");
	Thread.sleep(2000);
	dr.findElement(By.xpath("//input[@id='email']")).clear();
	boolean b=dr.findElement(By.xpath("//button[@id='loginbutton']")).isEnabled();
	System.out.println();
}
}
