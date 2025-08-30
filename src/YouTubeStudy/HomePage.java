package YouTubeStudy;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Reporter;

import MethodStudy.webDriverMethods;

public class HomePage {

@FindBy(name =  "search_query") private WebElement search;
@FindBy(xpath = "//button[@class='ytSearchboxComponentSearchButton']") private WebElement searchButton;
@FindBy(xpath = "(//a[@id='video-title'])[1]") private WebElement firstContent;
@FindBy(xpath = "//button[@class='ytp-fullscreen-button ytp-button']") private WebElement max;
//@FindBy(id = "skip-button:2") private WebElement skip;

public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void searchContent(String content, WebDriver driver) throws InterruptedException {
		search.sendKeys(content);
		searchButton.click();
		Thread.sleep(4000);
		firstContent.click();
		Thread.sleep(1000);
		max.click();
		
		FluentWait<WebDriver> wt = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(20)).
				                                                                                    pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class, ElementNotInteractableException.class);
		
		wt.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='skip-button:2']")));
		
		if(driver.findElement(By.xpath("//button[@id='skip-button:2']")).isDisplayed()) {
			driver.findElement(By.xpath("//button[@id='skip-button:2']")).click();
			Reporter.log("Skipped add.",true);
		}
		
		
	}
	

	
}
