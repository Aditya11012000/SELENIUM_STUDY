package setSizePosition;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetSize {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr= new ChromeDriver();
	dr.get("https://www.flipkart.com/");
	Thread.sleep(2000);
	dr.manage().window().maximize();
	Dimension d= new Dimension(500, 500);  // It will take minimum width up to 516 and minimum height up to 148 only.
     dr.manage().window().setSize(d);
     System.out.println(dr.manage().window().getSize());
}
}
