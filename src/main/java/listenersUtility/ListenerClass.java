package listenersUtility;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerClass implements ISuiteListener, ITestListener  {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(" Test Execution started");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Execution success");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Screenshot - Test Execution");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("  Test Execution Skipped");
	}

	@Override
	public void onStart(ISuite suite) {
		System.out.println("Report configuration - Suite Execution started");
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println(" Backup Report configuration - Suite Execution Finished");
	}
	
	

}
