package BaseClassUtilization;

import org.testng.annotations.Test;

import BaseClassUtilities.BaseClass;

public class NavigateFacebook extends BaseClass {
	@Test
	public void title() {
		System.out.println(driver.getTitle());
		
	}

}
