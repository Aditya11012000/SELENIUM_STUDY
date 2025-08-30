package IFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.globalsqa.com/demo-site/frames-and-windows/");
	
	Thread.sleep(3000);
	dr.findElement(By.xpath("//li[text()='iFrame']")).click();
//String text=	dr.findElement(By.xpath("//div[@class='header_mail']")).getText();
//System.out.println(text);
//dr.manage().window().maximize();
Thread.sleep(5000);

//dr.findElement(By.xpath("//a[@class='last_bc']")).click();
//dr.manage().window().minimize();
}
}
