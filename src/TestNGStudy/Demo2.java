package TestNGStudy;

import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Demo2 {
  @Test
  public void f() {
	  System.out.println("This is printing statement");
  }
  
  @Test
  public void G() {
	  Reporter.log("This is with 1 parameter");
	  Reporter.log("This is with 2 parameers", true);
  }
  @BeforeMethod
  public void G1() {
	  Reporter.log("This is before method.",true);
  }
}
