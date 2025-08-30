package LufthansaAirlines;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
//import org.testng.Reporter;

public class HomePage {
    @FindBy(xpath = "//span[contains(@class,'dropdown-content')]")	private WebElement tripDropdown;
    @FindBy(xpath = "//div[@class='selectable-result-list selectable-result-list-secondary']/ul/li[2]") private WebElement oneWay;
    
	@FindBy(xpath = "//input[@placeholder='From']") private WebElement fromCity;
	@FindBy(xpath = "//input[@placeholder='To']") private WebElement toCity;
	@FindBy(xpath = "/html/body/div[2]/div[4]/div/div/div[2]/div/div[1]/div[2]/div[1]/div/section/div[2]/div[1]/div/div/form/div[2]/div[1]/div/div[1]/div/div[1]/div[1]/div[2]/div/button") private WebElement cross;

	
	Actions act;
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	// To select the trip from the dropdown.
	public void selectTrip() throws InterruptedException {
		tripDropdown.click();
		Thread.sleep(1000);
		oneWay.click();
		Reporter.log("Trip has selected.",true);
	}
	
	// Passing  webdriver object as a parameter for actions class object
	public void enterFromCity(WebDriver driver) throws InterruptedException {
		fromCity.click();
		Reporter.log("Click on fromCity",true);
		Thread.sleep(1000);
		 act = new Actions(driver);
		 act.doubleClick(fromCity).perform(); // To select complete text.
		 act.sendKeys(Keys.BACK_SPACE).perform(); // To clear text.
		 Reporter.log("Clear the fromCity text",true);
		Thread.sleep(1000);
	fromCity.sendKeys("Bom"); 
	Reporter.log("Entered fromCity",true);
	}
	
	public void enterToCity(WebDriver driver) throws InterruptedException {
		toCity.click();
		Reporter.log("Click on the toCity",true);
		Thread.sleep(1000);
//		act = new Actions(driver);
//		act.doubleClick(toCity).perform();
//		act.sendKeys(Keys.BACK_SPACE);
//		Reporter.log("Clear the toCity text",true);
//		Thread.sleep(1000);
		toCity.sendKeys("Delhi");
		Reporter.log("Entered toCity",true);
	}
	
	
}
