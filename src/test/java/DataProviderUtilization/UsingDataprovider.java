package DataProviderUtilization;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class UsingDataprovider {
	
	@Test(dataProvider = "data")
	public void testScript(String un , String psw) {
		System.out.println(un +" "+psw);
	}
	
	@DataProvider
	public Object[][] data() {
		
		Object[][] obj = new Object[2][2];
		obj[0][0]="un1";
		obj[0][1]="psw1";
		obj[1][0]="un2";
		obj[01][1]="psw2";
		
		return obj;
	}

}
