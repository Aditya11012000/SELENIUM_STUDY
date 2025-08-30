package TestNGStudy;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class KeywordStudy {
	
	//Priority will work according to number line from -ve to +ve.
	// If priority of all methods will same, then methods will run alphabetically.
	
  @Test(priority = 3)
  public void f() {
	  Reporter.log("This is method f", true);
  }
  @Test(priority = 9)
  public void a() {
	  Reporter.log("This is method a",true);
  }
  @Test(priority  = -4)
  public void z() {
	  Reporter.log("This is method z", true);
  }
}
