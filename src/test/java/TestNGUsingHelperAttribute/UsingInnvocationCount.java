package TestNGUsingHelperAttribute;

import org.testng.annotations.Test;

public class UsingInnvocationCount {
	
	

	@Test (priority = 2,invocationCount = 1)
	public void login() {
		System.out.println("login");
	}
	
	@Test  (priority = 1,invocationCount = 1)
	public void register() {
		System.out.println("register");
	}
  
	@Test (priority = 3,invocationCount = 3)
	public void create() {
		System.out.println("create");
		
	}
}
