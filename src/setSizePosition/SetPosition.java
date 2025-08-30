package setSizePosition;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetPosition {
public static void main(String[] args) throws InterruptedException {
 WebDriver dr = new ChromeDriver();
 dr.get("https://www.flipkart.com/"); 
 Thread.sleep(2000);
 dr.manage().window().maximize();
 Point position = dr.manage().window().getPosition();
 System.out.println(position);
 Thread.sleep(2000);

 Point p = new Point(20,20);
 dr.manage().window().setPosition(p);
}
}
