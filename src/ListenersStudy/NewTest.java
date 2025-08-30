package ListenersStudy;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//@Listeners(ListenersStudy.Listener.class)
public class NewTest {
  @Test
  public void f() {
	  Assert.fail();
	  Reporter.log("Method f is running",true);  
  }
  
  @Test
  public void g() {
	  Reporter.log("Method g is running",true);
  }
  
  @Test(dependsOnMethods = "f")
  public void h() {
	  Reporter.log("Method h is running",true);
  }
  
 
}
