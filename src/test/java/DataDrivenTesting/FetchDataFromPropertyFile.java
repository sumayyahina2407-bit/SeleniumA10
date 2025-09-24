package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileNotFoundException;

public class FetchDataFromPropertyFile {

	public static void main(String[] args) throws IOException, InterruptedException   {
		// step 01 : convert the physical file into java object 
		FileInputStream fis = new FileInputStream("./src/test/resources/data.properties");
		
		// step 02 : create property file object 
		Properties prop = new Properties();
		
		// step 03: load data from java obj to property obj 
		prop.load(fis);
		
		// step 04 : fetch data from the property obj using key 
	      String data = prop.getProperty("url");
	      
	     String browser = prop.getProperty("browser");
	     
	     String un = prop.getProperty("username");
	     
	   String psw = prop.getProperty("password");
	   
	String  time =  prop.getProperty("timeouts");
	
	//System.out.println(data);
	//System.out.println(browser);
	//System.out.println(un);
	//System.out.println(psw);
	//System.out.println(time);
	
	long t = Long.parseLong(time);
		
		// launch the browser 
		WebDriver driver = new ChromeDriver();
		
		// maximize the window 
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(t));
		
		//navigate to an application 
		driver.get(data);
		Thread.sleep(3000);
		
		//identify the email and pass the data 
		driver.findElement(By.id("email")).sendKeys(un);
		
		//identify the password and pass the data 
		driver.findElement(By.id("pass")).sendKeys(psw);
		
		Thread.sleep(3000);
		
		//close the browser 
		driver.quit();

	}

}
