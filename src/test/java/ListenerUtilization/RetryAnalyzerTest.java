package ListenerUtilization;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryAnalyzerTest {
	@Test(retryAnalyzer = listenersUtility.RetryAnalyzer.class)
	public void retry() {
		System.out.println("Test");
		Assert.fail();
	}

}
