package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathKeywords {
	
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//navigate to the application
		driver.get("https://www.facebook.com/");
		
		//identify UN TF and pass the text
		driver.findElement(By.xpath("//input[@name='email' or @aria-label='Email address or phone number']")).sendKeys("Selenium");
		
		//identify PWD TF and pass the text
		driver.findElement(By.xpath("//input[@name='pass' and @placeholder='Password']")).sendKeys("1234abc");
		
		//identify login button and click on 
		driver.findElement(By.xpath("//button[contains(@data-testid,'r') or text()='Log in']")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
	}
	
	}
