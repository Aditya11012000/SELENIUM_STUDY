package TestNGStudy;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class GroupingStudy2 {
  @Test (groups="regression")
  public void TC6() {
	  Reporter.log("This is regression TC6 ",true);
  }
  
  @Test (groups="sanity")
  public void TC7() {
	  Reporter.log("This is sanity TC7 ",true);
  }
  
  @Test (groups="regression")
  public void TC8() {
	  Reporter.log("This is regression TC8 ",true);
  }
  
  @Test (groups="regression")
  public void TC9() {
	  Reporter.log("This is regression TC9 ",true);
  }
  
  @Test (groups="sanity")
  public void TC10() {
	  Reporter.log("This is regression TC10 ",true);
  }
}


// We can add groups in xml file as below

//<groups>
//<run>
//<include name="regression"></include> // Either use exclude or include
//<exclude name="sanity"></exclude>
//</run>
//</groups>
