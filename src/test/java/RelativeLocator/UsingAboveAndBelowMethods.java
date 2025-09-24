package RelativeLocator;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.locators.RelativeLocator;

	public class UsingAboveAndBelowMethods {

		public static void main(String[] args) throws InterruptedException {
			
			//launch the browser
			WebDriver driver= new ChromeDriver();
			
			//maximize the window
			driver.manage().window().maximize();
			
			//navigate to the application
			driver.get("https://www.facebook.com/");
			
			//Identify password TF
			WebElement pswd = driver.findElement(By.id("pass"));
			//pswd.sendKeys("abcd123");
			//Thread.sleep(3000);
			
			//Identify username TF
			WebElement un = driver.findElement(RelativeLocator.with(By.tagName("input")).above(pswd));
			//un.sendKeys("selenium");
			
			//Identify login button
			WebElement login = driver.findElement(RelativeLocator.with(By.tagName("button")).below(pswd));
			
			un.sendKeys("selenium");
			pswd.sendKeys("abcd123");
			login.click();
			
			Thread.sleep(3000);
			
			//close the browser
			driver.quit();
		}

	}

