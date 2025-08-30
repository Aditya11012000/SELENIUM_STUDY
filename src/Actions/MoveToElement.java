package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver dr = new ChromeDriver();
		dr.get("https://vctcpune.com/selenium/practice.html");
		dr.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement aboutUs= dr.findElement(By.linkText("About Us"));
		Thread.sleep(2000);
		Actions act = new Actions(dr);
//		act.click(aboutUs).perform();
		
		act.moveToElement(aboutUs);// It will move the focus to that element only.
		act.click().perform(); //Then the we don't need to pass the element.
		
	}

}
