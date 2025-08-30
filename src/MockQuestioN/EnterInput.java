package MockQuestioN;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnterInput {
	
	public static void main(String []args){

		WebDriver dr = new ChromeDriver();

		dr.get("https://www.facebook.com/login.php/");
		
   dr.findElement(By.xpath("//input[@id='email']")).sendKeys("Aditya");

		}
}
