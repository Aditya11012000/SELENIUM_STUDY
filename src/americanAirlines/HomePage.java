package americanAirlines;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
	@FindBy(xpath = "//span[text()='One way']") private WebElement radioButton;
	@FindBy(id = "reservationFlightSearchForm.originAirport") private WebElement fromCity;
@FindBy(xpath = "//UL[@ID='ui-id-1']/li[1]/a") private WebElement srcCity;
@FindBy(id = "reservationFlightSearchForm.destinationAirport") private WebElement toCity;
@FindBy(xpath = "//ul[@id='ui-id-2']/li[1]/a") private WebElement destCity;

@FindBy(xpath = "(//button[@class='ui-datepicker-trigger'])[1]") private WebElement date;
@FindBy(xpath = "(//table[@class='ui-datepicker-calendar'])[1]/tbody/tr[3]/td[5]/a") private WebElement selectedDate;

@FindBy(id = "flightSearchForm.adultPassengerCount") private WebElement adults;
@FindBy(id="flightSearchForm.childPassengerCount") private WebElement children;

@FindBy(id = "bookingModule-submit") private WebElement search;

public HomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void selectRadioButton() {
radioButton.click();
}

public void selectSourceCity(String name) throws InterruptedException {
	Thread.sleep(4000);
	fromCity.sendKeys(name);
	Thread.sleep(3000);
	srcCity.click();
}

public void selectDestinationCity(String name) throws InterruptedException {
	toCity.sendKeys(name);
	Thread.sleep(2000);
	destCity.click();
}

public void selectAdults(String n) throws InterruptedException {
	Select sel= new Select(adults);
	Thread.sleep(1000);
	adults.click();
	sel.selectByValue(n);
	Thread.sleep(2000);
	
}
 
public void clickOnDate() throws InterruptedException {
	Thread.sleep(2000);
	date.click();
}
public void selectDate() throws InterruptedException {
	Thread.sleep(2000);
	date.click();
	Thread.sleep(2000);
	selectedDate.click();
}

public void selectChildren(String n) throws InterruptedException {
	Select sel = new Select(children);
	children.click();
	Thread.sleep(2000);
	sel.selectByValue(n);
}
public void searchFlight() {
	search.click();
}


}
