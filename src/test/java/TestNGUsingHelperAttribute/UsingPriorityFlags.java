package TestNGUsingHelperAttribute;

import org.testng.annotations.Test;

public class UsingPriorityFlags {
	
	@Test (priority = 2)
	public void login() {
		System.out.println("login");
	}
	
	@Test (priority = 1)
	public void Register() {
		System.out.println("register");
	}

	@Test (priority = 3)
	public void create() {
		System.out.println("create");
	}
}
