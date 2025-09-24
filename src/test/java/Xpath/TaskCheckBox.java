package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskCheckBox {

	public static void main(String[] args) throws InterruptedException {
		//launching the browser
				WebDriver driver=new ChromeDriver();
				//maximize the window
				driver.manage().window().maximize();
				//opeing the application
				driver.get("https://demoapps.qspiders.com/ui/checkbox?sublist=0");
				//waiting statement
				Thread.sleep(20000);
				
				//identify the element and click the checking the check box
				driver.findElement(By.xpath("//input[@id='domain_c']")).click();
				Thread.sleep(3000);
				
				driver.findElement(By.xpath("//input[@name='mode' and @id='mode_b']")).click();
				Thread.sleep(3000);
				
				driver.findElement(By.xpath("// input[@type='checkbox' and @id='mode_f']")).click();
				Thread.sleep(3000);
				
				driver.findElement(By.xpath("//input[@value='Continue']")).click();
				Thread.sleep(3000); 
				
				//closing the browser
				driver.quit();
	}

}
