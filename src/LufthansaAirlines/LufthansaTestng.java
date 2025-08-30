package LufthansaAirlines;

import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LufthansaTestng extends Base {
	HomePage hp;
	
	@BeforeClass
	 public void vaidatePreconditions() throws InterruptedException {
     launchBrowser();
  Thread.sleep(2000); 
  hp= new HomePage(driver);
  hp.selectTrip();
  Thread.sleep(1000);
 hp.enterFromCity(driver);
 Thread.sleep(1000);
 hp.enterToCity(driver); 
 
	  }
	
  @Test
  public void f() throws InterruptedException {
	  
	 Reporter.log("Test case passed",true);
  }
}
