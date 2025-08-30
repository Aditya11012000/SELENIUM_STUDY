package dynamic_UnOrderedList;

import java.awt.Window;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementMakeMyTrip {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.makemytrip.com/");
	dr.manage().window().maximize();
	dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	
	dr.findElement(By.xpath("//span[@class='commonModal__close']")).click();
	   Thread.sleep(4000);
     dr.findElement(By.id("fromCity")).click();
//     dr.findElement(By.id("fromCity")).clear();
     Thread.sleep(2000);
     WebElement el=dr.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div/div[2]/div[1]/div[1]/div[1]/div/div/div/input"));
     el.sendKeys("Amravati");
     Thread.sleep(4000);
     List<WebElement> list = dr.findElements(By.xpath("//ul[@class='react-autosuggest__suggestions-list']/li/div/div/p[1]"));
     
     for(WebElement city : list) {
    	 System.out.println(city.getText());
     }
     
//	dr.findElement(By.xpath("//input[@class='react-autosuggest__input react-autosuggest__input--open']")).sendKeys("Mumbai");
	
}
}
//*[@id="top-banner"]/div[2]/div/div/div/div/div[2]/div[1]/div[2]/div[1]/div/div/div/input

//*[@id="top-banner"]/div[2]/div/div/div/div/div[2]/div[1]/div[1]/div[1]/div/div/div/input

// /html/body/div/div/div[2]/div/div/div/div/div[2]/div[1]/div[1]/div[1]/div/div/div/input