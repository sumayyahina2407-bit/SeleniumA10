package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingSVGTagsUsingNameFunc {

	public static void main(String[] args) throws InterruptedException {
		       //launch the browser
				WebDriver driver = new ChromeDriver();
				
				//navigate to the application
				driver.get("https://www.flipkart.com/");
				//identify search bar text field
				driver.findElement(By.name("q")).sendKeys("mobile");
				//click on search
				driver.findElement(By.xpath("//*[name()='svg'][@height='24']")).click();
				
				Thread.sleep(3000);
				
				//close the browser
				driver.quit();
}
}