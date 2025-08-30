package TestNGStudy;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class KeywordsStudy2 {
	
  @Test(invocationCount = 5)  
  public void f() {
	  Reporter.log("This is method f", true);
  }
  
  @Test(enabled = true)
  public void h() {
	  Reporter.log("This is method h",true);
  }
  
  @Test(dependsOnMethods = "k")
  public void j() {
	  Reporter.log("This is method j",true);
  }

  @Test(timeOut = 1000)
  public void k() throws InterruptedException {
	  Reporter.log("This is method k",true);
  }
}
