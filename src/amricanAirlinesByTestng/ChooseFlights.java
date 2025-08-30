package amricanAirlinesByTestng;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class ChooseFlights {
@FindBy(id="w22") private WebElement sort;
@FindBy(xpath = "//ul[@id='w23']/li[2]/a") private WebElement sortedElement;
@FindBy(xpath = "(//div[contains(@class,'bound-table-flightline')])[1]/div[2]/div[1]/div/div") private WebElement flight;
@FindBy(xpath="//button[@class='custom-close icon-remove action-close']") private WebElement closeButton;
@FindBy(xpath = "//span[text()='continue']") private WebElement continueButton;

public ChooseFlights(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void sortBy() throws InterruptedException {
	Thread.sleep(2000);
	sort.click();
	Thread.sleep(3000);
	sortedElement.click();
}

public void selectFlight() throws InterruptedException {
	
	flight.click();
	Thread.sleep(3000);
}

public void closePopUp() throws InterruptedException {
	if(closeButton.isDisplayed()) {
		closeButton.click();
		Reporter.log("PopUp Closed.",true);
		Thread.sleep(3000);
	}
}

public void continueBooking() {
	continueButton.click();
}
}
