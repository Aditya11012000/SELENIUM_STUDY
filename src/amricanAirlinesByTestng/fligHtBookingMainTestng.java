package amricanAirlinesByTestng;

import java.time.Duration;

import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class fligHtBookingMainTestng  extends Base{
	@BeforeClass
	public void launchBrowser() {
		openBrowswer();
	}
	
	@BeforeMethod
	public void preconditions() throws InterruptedException {
		HomePage hm = new HomePage(driver);
		Utility.scrollPage(driver);
		hm.selectRadioButton();
		hm.selectSourceCity("washing");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		hm.selectDestinationCity("california");
		hm.selectAdults("1");
		hm.selectDate();
		hm.selectChildren("0"); 
//		fb.saveScreenshot(driver);
		Thread.sleep(2000);
		hm.searchFlight();		
		
		ChooseFlights ch = new ChooseFlights(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		Utility.scrollPage(driver);
		Thread.sleep(1000);
		ch.sortBy();
		Thread.sleep(3000);
		ch.selectFlight();
		Thread.sleep(1000);
       ch.closePopUp();
		ch.continueBooking();
		
	}
  @Test
  public void f() {
	  Reporter.log("TC passed");
  }
}
