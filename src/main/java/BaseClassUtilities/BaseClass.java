package BaseClassUtilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	protected WebDriver driver=null;
	@BeforeSuite
	public void bs() {
		System.out.println(" BS - con to database");
	}
	
	@AfterSuite
	public void as() {
		System.out.println("AS - Discon to database");
		
	}

	@BeforeTest
	public void bt() {
		System.out.println("BT - Configurating parallel execution");
	}
	
	@AfterTest
	public void at() {
		System.out.println("AT - parallel execution");
	}
	
	@BeforeMethod
	public void bm() {
		System.out.println("BM - login ");
		//driver.findElement(By.id("email")).sendKeys("selenium");
	//	driver.findElement(By.id("pass")).sendKeys("abc@12345");
	//	driver.findElement(By.name("login")).click();
		
	}
	
	@BeforeClass
	public void bc() {
		System.out.println("BC - Launch the browser");
		//launch the browser 
	//	 driver=new ChromeDriver();
		
		//maximize the window 
	//	driver.manage().window().maximize();
		
		//implicit wait 
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an application 
	//	driver.get("https://www.facebook.com/");
	}
	
	@AfterClass
	public void ac() {
		System.out.println("AC - Quit");
	//	driver.quit();
	}
	
	@AfterMethod
	public void am() {
		System.out.println("AM - logout");
	}
}
