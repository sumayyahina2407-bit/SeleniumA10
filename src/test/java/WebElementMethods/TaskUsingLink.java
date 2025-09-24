package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class TaskUsingLink {

	public static void main(String[] args) throws InterruptedException {
		

		//launching the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//opening  the application
		driver.get("https://demoapps.qspiders.com/ui/link?sublist=0");
		//waiting statement
		Thread.sleep(20000);
		
		//identity the element 
		driver.findElement(By.xpath("//a[text()='Women']")).click();
		Thread.sleep(20000);
		 
	     WebElement price = driver.findElement(By.xpath("//h2[text()='Bags']/ancestor::article[@class='font-bold w-full px-4']/descendant::p[@class='text-sm py-1']"));
		System.out.println(price.getText());
		//closing the browser
		driver.quit();


	}

}
