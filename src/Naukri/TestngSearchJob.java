package Naukri;

import java.io.IOException;
import java.time.Duration;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestngSearchJob extends Base {
	NaukriHomePage hm;
	ApplyFilters filter;
	
	@BeforeClass
	public void launchBrowser() throws IOException {
//		String url= Utility.readDataFromFile("url");
		openBrowser();
	}
	
  @Test
  public void searchOpportunities() throws InterruptedException, IOException {
	 hm= new NaukriHomePage(driver);
	 hm.enterDesignation("Tes");
     Thread.sleep(1000);
	 hm.selectExperience(); 
	 Thread.sleep(1000);
	 hm.enterLocation("Pune");
	 Thread.sleep(1000);
	 hm.searchJob();
	 
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(6000));
	 filter= new ApplyFilters(driver);
	 filter.selectWorkMode("office");
	 Thread.sleep(1000);
//	 Utility.saveScreenshot(driver, "QA3");
	 Thread.sleep(1000);
 filter.selectDepartment("QA","Sports","Quality Assurance",driver);
 Thread.sleep(1000);
 filter.selectFreshnessByDays("3 days");
	 
  }
}
