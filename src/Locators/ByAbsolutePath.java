package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByAbsolutePath {

	public static void main(String[] args) {
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.facebook.com/login/");
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		String text=dr.findElement(By.xpath("/html/body/div/div/div/div/div[2]/div/span/div")).getText();
         System.out.println(text);
         
         
       
         
         
	}

}
