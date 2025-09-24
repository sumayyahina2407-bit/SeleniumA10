package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample {

	public Sample() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// launch the browser 
				WebDriver driver = new ChromeDriver();
				
				// maximize the web page 
				 driver.manage().window().maximize();
				 
				 // navigate to the application 
				 driver.get("https://www.facebook.com/");
				 
			WebElement un = driver.findElement(By.xpath("(//input)[3]"));
			un.sendKeys("Abcd");
			                  

}
}
