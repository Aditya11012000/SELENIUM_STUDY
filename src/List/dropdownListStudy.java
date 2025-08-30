package List;

import java.util.ArrayList;
   
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import MethodStudy.webDriverMethods;

public class dropdownListStudy {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.navigate().to("https://www.facebook.com/r.php?entry_point=login");
//	dr.manage().window().maximize();
	Thread.sleep(2000);
	
	WebElement year=dr.findElement(By.id("year"));
  
	Select s1 = new Select(year); 
	
	s1.selectByVisibleText("2018");
	Thread.sleep(2000);
	s1.selectByIndex(19);
	Thread.sleep(2000);
	s1.selectByValue("1976");
	
	//System.out.println(s1.isMultiple());
	boolean result = s1.isMultiple();
	
	System.out.println(s1.getFirstSelectedOption().getText());
Thread.sleep(3000);
List<WebElement> yearOptionList = s1.getOptions();	
//Printing dropdownList by using foreach loop
//	for(WebElement y :yearOptionList) 
//	{
//		System.out.println(y.getText());
//	}
	
	//Printing dropdownList by using iterator
//	Iterator<WebElement> it = yearOptionList.iterator();
//	while(it.hasNext())
//	{
//		System.out.println(it.next().getText());
//	}
	
}
}
