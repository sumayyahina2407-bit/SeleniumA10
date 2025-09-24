package BaseClassUtilization;

import org.testng.annotations.Test;

import BaseClassUtilities.BaseClass;

public class TestScript extends BaseClass {
	
	@Test
	public void create() {
		System.out.println("Test Create");
	}
	@Test
	public void modify() {
		System.out.println("Test Modify");
	}

}
