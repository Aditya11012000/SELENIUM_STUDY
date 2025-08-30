package MockQuestioN;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonFunctionality {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver dr = new ChromeDriver();
		
	dr.get("https://www.facebook.com/r.php?locale=en_GB&display=page");	
	dr.manage().window().maximize();
	Thread.sleep(4000);
	
	boolean b = dr.findElement(By.xpath("//input[@value='2']")).isSelected();	
	
	if(b==false)
	{
		dr.findElement(By.xpath("//input[@value='2']")).click();
	}
	}
	}

