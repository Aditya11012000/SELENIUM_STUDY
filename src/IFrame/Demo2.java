package IFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://ui.vision/demo/webtest/frames/");
	dr.manage().window().maximize();
	Thread.sleep(2000);
	WebElement text= dr.findElement(By.xpath("//iframe[@src='https://docs.google.com/forms/d/1yfUq-GO9BEssafd6TvHhf0D6QLDVG3q5InwNE2FFFFQ/viewform?embedded=true']"));
	dr.switchTo().frame(text);
	String s=dr.findElement(By.xpath("//title[text()='Form Filling Demo Page']")).getText();
  System.out.println(s);
}
}
