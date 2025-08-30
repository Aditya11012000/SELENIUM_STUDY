package TestNGStudy;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class GroupingStudy {
  @Test(groups = "sanity")
  public void TC1() {
	  Reporter.log("This is sanity TC1",true);
  }
  
  @Test(groups = "regression")
  public void TC2() {
	  Reporter.log("This is regression TC2",true);
  }
  
  @Test(enabled = true, groups = "sanity")
  public void TC3() {
	  Reporter.log("This is regression TC3",true);
  }
  
  @Test(groups = "sanity")
  public void TC4() {
//	  Assert.fail();
	  Reporter.log("This is sanity TC4",true);
  }
  
  @Test(groups = "sanity")
  public void TC5() {
	  Reporter.log("This is sanity TC5",true);
  }
}
