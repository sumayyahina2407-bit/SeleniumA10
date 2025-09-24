package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByContains {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		WebDriver driver = new ChromeDriver();
		
		//maximize the browser 
		
		driver.manage().window().maximize();
		
		//navigate to an application 
		
		driver.get("https://www.facebook.com/");
		
		// identify the username text field by using x path by contain and pass the text 
		
	//	driver.findElement(By.xpath("//input[contains(@data-testid,\"royal-e\")]")).sendKeys("selenium");
		
		// identify the password tf by using xpath by contain and pass the text 
		
	//	driver.findElement(By.xpath("//input[contains(@placeholder,\"P\")]")).sendKeys("1234");
		
		// identify the log in buuton by using xpath by contain and click on it 
		
	//	driver.findElement(By.xpath("//button[contains(text(),\"Log in\")]")).click();
		
		// identify the forgotten password tf and click on it 
		// using xpath by contain ---> text
		
		driver.findElement(By.xpath("//a[contains(text(),'Fo')]")).click();
		
		// identify the ph tf and pass the text 
		// using xpath by contain ---> attribute
		driver.findElement(By.xpath("//input[contains(@placeholder,\"Email a\")]")).sendKeys("9848837127");
		
		//identify the search button and click on it 
		driver.findElement(By.xpath("//button[contains(text(),S)]")).click();
		
		Thread.sleep(3000);
		//close the browser 
		driver.quit();

	}

}
