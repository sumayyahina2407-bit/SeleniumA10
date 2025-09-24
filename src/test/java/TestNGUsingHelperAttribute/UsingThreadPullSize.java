package TestNGUsingHelperAttribute;

import org.testng.annotations.Test;

public class UsingThreadPullSize {
	

	@Test (priority = 2,invocationCount = 1)
	public void login() {
		System.out.println("login");
	}
	
	@Test  (priority = 1,enabled= false)
	public void register() {
		System.out.println("register");
	}
  
	@Test (priority = 3,invocationCount = 3,threadPoolSize = 3)
	public void create() {
		System.out.println("create");
		
	}

}
