package dynamic_UnOrderedList;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsUnorderedList {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr = new ChromeDriver();
	dr.get("https://www.amazon.com/");
	dr.manage().window().maximize();
	dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	
	dr.findElement(By.id("twotabsearchtextbox")).sendKeys("Lap");
	
	Thread.sleep(2000);
	
	List<WebElement> listElements = dr.findElements(By.xpath("//div[@class='left-pane-results-container']/div"));
	
	for(WebElement el: listElements) {
		System.out.println(el.getText());
	}
	
	String expectedText= "laptop cleaner kit";
	
	for(WebElement element:listElements) {
		String actualText= element.getText();
		if(actualText.equalsIgnoreCase(expectedText)) {
			element.click();
			break;
		}
	}
	
	
}
}
