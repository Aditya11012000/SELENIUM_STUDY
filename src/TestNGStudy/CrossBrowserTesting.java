package TestNGStudy;				

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class CrossBrowserTesting {
	
//  @Test
//  @Parameter(names = "Browser")
//  public void testChromeBrowser() throws InterruptedException {
//	  WebDriver dr= new ChromeDriver();
//	  dr.get("https://www.flipkart.com/");
//	  Reporter.log("Flipkart opened.",true);
////	  Thread.sleep(6000);
////	  dr.close();
//  }
//  
//  @Test
//  @Parameter(names = "Browser")
//  public void testEdgeBrowser() throws InterruptedException { 
//	  WebDriver dr = new EdgeDriver();
//	  dr.get("https://www.amazon.com/");
//	  Reporter.log("Amazon opened.",true);
////	  Thread.sleep(6000);
////	  dr.close();
////	  Assert.fail();
//  }
	
	
	@Parameters("Browser")
	 @Test
	public void browsertesting(String browsername) throws InterruptedException
	  {
		
		WebDriver driver = null;
		  if(browsername.equalsIgnoreCase("chrome"))
		  {
			    driver=new ChromeDriver();
			  Reporter.log("Chrome browser opened.", true);
				
			  }
		  else if(browsername.equalsIgnoreCase("firefox"))
		  {
			    driver=new FirefoxDriver();
			  Reporter.log("Firefox browser opened.", true);
			
		  }
		  else if(browsername.equalsIgnoreCase("edge"))
		  {
			    driver=new EdgeDriver();
			  Reporter.log("Edge browser opened.", true);
		  }
		  driver.get("https://www.amazon.in/ref=nav_logo");
		  Reporter.log("Navigeted to url.", true);
}
}
