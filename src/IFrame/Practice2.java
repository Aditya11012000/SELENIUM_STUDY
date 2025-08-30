package IFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practice2 {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.hyrtutorials.com/p/frames-practice.html");
	Thread.sleep(2000);
	
	WebElement frame = dr.findElement(By.xpath("//iframe[@id='frm3']"));
	dr.switchTo().frame(frame);  // Switching by frame webelement
	
	WebElement list = dr.findElement(By.xpath("//select[@id='selectnav1']"));
	Select s1= new Select(list);
	s1.selectByContainsVisibleText("YouTube Courses");
	Thread.sleep(2000);
	
}
}
