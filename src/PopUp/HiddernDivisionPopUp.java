package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddernDivisionPopUp {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.makemytrip.com/");
	String text = dr.findElement(By.xpath("//label[text()='Mobile Number']")).getText();
	System.out.println(text);
	Thread.sleep(2000);
	dr.findElement(By.xpath("//span[@class='commonModal__close']")).click();
	Thread.sleep(2000);
	dr.findElement(By.xpath("//li[@data-cy='mulitiCityTrip']")).click();
	
	
}
}
