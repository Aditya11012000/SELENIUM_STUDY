package ListenersStudy;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Listener implements ITestListener {

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("Test case "+result.getName()+" has been passed",true);
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("Test case "+result.getName()+" has been failed",true);
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("Test case "+result.getName()+" has  been skipped.",true);
	}
	
}
