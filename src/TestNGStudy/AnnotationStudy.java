
package TestNGStudy;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationStudy {
  @Test
  public void f() {
	  Reporter.log("This is test method f",true);
  }
  
  @BeforeTest
  public void a() {
	  Reporter.log("This is before test method a", true);
  }
  

  @Test
  public void h() {
	  Reporter.log("This is test method",true);
  }
 
@BeforeMethod
  public void g() {
	  Reporter.log("This is BEFORE method",true);
  }
  
  @BeforeClass
  public void z() {
	  Reporter.log("This is before class method z", true);
  }
}
