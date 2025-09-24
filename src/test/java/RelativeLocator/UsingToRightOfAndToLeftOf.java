package RelativeLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingToRightOfAndToLeftOf {

	public static void main(String[] args) throws InterruptedException {
				//launch the browser
				WebDriver driver= new ChromeDriver();
				
				//maximize the window
				driver.manage().window().maximize();
				
				//navigate to the application
				driver.get("https://www.flipkart.com/");
				
				//Identify cart link
				WebElement cart = driver.findElement(By.linkText("Cart"));
				Thread.sleep(3000);
				
				//Using Cart identify "login" button and click on it
				driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(cart)).click();
				Thread.sleep(3000);
				
				//navigate back to home page
				driver.navigate().back();
				Thread.sleep(3000);
				
				//Handle login popup
				//driver.findElement(By.xpath("//span[@role=\"button\"]")).click();
				//Thread.sleep(3000);
				
				
				//identify cart link
				WebElement cart1 = driver.findElement(By.linkText("Cart"));
				Thread.sleep(3000);
				
				//using cart Identify "Become a seller" and click on it
				driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(cart1)).click();
				Thread.sleep(3000);
				
				//close the browser
				driver.quit();
				

	}

}

