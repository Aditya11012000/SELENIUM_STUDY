package List;

//import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import MethodStudy.webDriverMethods;

public class multipleOptionList {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver dr = new ChromeDriver();
	
	dr.get("https://www.softwaretestingmaterial.com/sample-webpage-to-automate/");
	
WebElement element = dr.findElement(By.xpath("//select[@class='spTextField']"));
Select s2= new Select(element);

dr.manage().window().maximize();
Thread.sleep(2000);
s2.selectByIndex(2);
s2.selectByIndex(3);
s2.selectByIndex(0);

//s2.deselectAll();
Thread.sleep(3000);
s2.deselectByIndex(3);
Thread.sleep(3000);
s2.deselectByValue("msperformance");
Thread.sleep(2000);
//s2.deselectByVisibleText(null)

List<WebElement> opt = s2.getAllSelectedOptions();
Iterator<WebElement> it = opt.iterator();
while(it.hasNext()) {
 System.out.println(it.next().getText());
}
	
//	WebElement el = dr.findElement(By.xpath("//select[@name='dropdown']"));
//	Select s1= new Select(el);
//	dr.manage().window().maximize();
//	s1.selectByValue("ddqtp");
//	List<WebElement> allOpt= s1.getOptions();
//	Iterator<WebElement> it = allOpt.iterator();
//	while(it.hasNext()) {
//		System.out.println(it.next().getText());
//	}
}
}
