package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import BaseClassUtilities.BaseClass;

public class ZomatoApplication extends BaseClass {
	@Test (groups = "functional TC")
	@Parameters("browser")
	public void Amazon(String BROWSER) throws InterruptedException {
		// launch the browser 
		
				 WebDriver driver = null;
				 if(BROWSER.equals("chrome")) {
					 driver=new ChromeDriver();
				 }
				 else if(BROWSER.equals("edge")) {
					 driver = new EdgeDriver();
				 }
				 else if(BROWSER.equals("firefox")) {
					 driver = new FirefoxDriver();
				 }
				 else{
					driver=new ChromeDriver(); 
				 }
				 
		 
		 //maximize the window 
		 driver.manage().window().maximize();
		 
		 //implicit wait 
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		 
		 // navigate the application 
		 driver.get("https://www.zomato.com/");
		 Thread.sleep(3000);
		   Reporter.log("Zomato", true);
		 
		 //close the browser 
		 driver.quit();
}
}