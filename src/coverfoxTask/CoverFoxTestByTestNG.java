package coverfoxTask;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException; 
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(coverfoxTask.Listner.class)
public class CoverFoxTestByTestNG extends Base{
	
	CoverfoxHomePage homePage;
	CoverfoxAddressDetails address;
	CoverfoxHealthPlan healthPlan;
	CoverfoxMemberDetails memberDetails;
	CoverfoxResultPage result;
	
	@BeforeClass
	public void toLaunchBrowser()
	{
		openBrowser();
	}
	
	@BeforeMethod
	public void  coverFoxPreconditions() throws EncryptedDocumentException, IOException, InterruptedException
	{
		homePage = new CoverfoxHomePage(dr);
		homePage.selectGender();
		Thread.sleep(2000);
		healthPlan=new CoverfoxHealthPlan(dr);
		healthPlan.clickFather();
		healthPlan.clickNext();
		Thread.sleep(2000);
		memberDetails= new CoverfoxMemberDetails(dr);
		memberDetails.selectMyAge();
		memberDetails.selectFatherAge();
		memberDetails.clickNext();
		Thread.sleep(2000);
		  
		  address = new CoverfoxAddressDetails(dr);
		  address.enterPincode(Utility.takeDataFromexcel("Sheet6", 0, 0));
		  address.enterFatherPincode(Utility.takeDataFromexcel("Sheet6", 0, 1));
		  address.enterMobileNumber(Utility.takeDataFromexcel("Sheet6", 0, 2));
		  address.clickContinue();		
		 Thread.sleep(3000);
		 Utility.saveScreenshot(dr, "Adress01");
	}
	
  @Test
  public void validateNoOfPlans() throws IOException 
  {
	  result = new CoverfoxResultPage(dr);
//	  int noOfPlansFromText= result.getActualPlansFromText();
//	  int noOfPlansFromCards= result.getVisiblePlansFromPlanCards();
	  
	   Assert.assertEquals(result.actualComponants, result.visibleComponants, "Test case has been failed. Number of plans are not matching.");
	   Reporter.log("Test case validateNoOfPlans has passed.",true);
	   Utility.saveScreenshot(dr, "Result01");
  }
  
  @AfterClass
  public void closeBrowser() throws InterruptedException {
	  Thread.sleep(2000);
	  dr.close();
  }
}
