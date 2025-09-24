package ListenerUtilization;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseClassUtilities.BaseClass;


@Listeners(listenersUtility.ListenerClass.class)

public class ListenerTest extends BaseClass {
	@Test
	public void demo() {
		System.out.println("Listeners Class");
		//failed the method
		Assert.fail();
	}
	
	@Test (dependsOnMethods = "demo")
	public void demo_1() {
		//skipped the method
		System.out.println("demo");
	}

}

