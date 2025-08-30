package YouTubeStudy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UTubeTestNG {
	
	WebDriver driver;
	HomePage hm;
	
	@BeforeClass
	public void preconditions() throws InterruptedException {
		 driver = new ChromeDriver();
		driver.get("https://www.youtube.com/");
		driver.manage().window().maximize();
		
		hm= new HomePage(driver);
		hm.searchContent("sdet", driver);
		
	}
	
  @Test
  public void f() {
	  Reporter.log("This is test method.",true);
  }
}
