package IFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practice1 {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.hyrtutorials.com/p/frames-practice.html");
	Thread.sleep(2000);
	//Here we are accessing the element from main page
	WebElement techNews =dr.findElement(By.linkText("Tech News"));
	System.out.println(techNews.getText());
	
	dr.switchTo().frame("frm1");   //Switching to the internal frame
	
	//Accessing the element from internal frame 1
	WebElement el= dr.findElement(By.xpath("//select[@id='selectnav1']"));
	Select s1= new Select(el);
	Thread.sleep(1000);
	s1.selectByContainsVisibleText("Tutorials");
	Thread.sleep(1000);
//	System.out.println(techNews.getText());  // It will show exception because currently focus is on the internal frame.
	dr.switchTo().parentFrame();
	System.out.println(techNews.getText());
}
}
