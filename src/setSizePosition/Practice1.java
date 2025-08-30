package setSizePosition;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.flipkart.com/");
		dr.manage().window().maximize();
		Thread.sleep(2000);
		
		Dimension d= new Dimension(500, 500);
		dr.manage().window().setSize(d);
		
		// It will move the window horizontally in right direction by X and vertically in downward direction by Y.
		Point p = new Point(512, 200);
//		Point p = new Point(500, -200); // Negative value ill move in opposite direction.
//		Point p= new Point(0, 0); 
		Thread.sleep(2000);
		
		dr.manage().window().setPosition(p);
		
	}

}
