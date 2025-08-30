package coverfoxTask;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Listner implements ITestListener {

@Override
public void onTestSuccess(ITestResult result) {
	Reporter.log("Test case "+result.getName()+" has been passed.",true);
}	
}
