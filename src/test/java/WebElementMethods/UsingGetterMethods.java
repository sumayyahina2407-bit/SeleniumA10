package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class UsingGetterMethods {

	public static void main(String[] args) {
		// launch the browser 
		
		WebDriver driver = new ChromeDriver();
		
		// maximize the browser 
		
		driver.manage().window().maximize();
		
		// navigate to an application 
		
		driver.get("https://www.facebook.com/");
		
		//identify the element 
		
		WebElement element = driver.findElement(By.xpath("//a[contains(text(),'Fo')]"));
		
		// fetch the text 
		System.out.println(" visible text :" +element.getText());
		
		//fetch the tagname
		System.out.println(" tagname" +element.getTagName());
		
		//fetch the attribute
		
		System.out.println(" attribute "+element.getAttribute("id"));
		
		// fetch the size of the element 
		
		System.out.println("size(dimension class) of the element :"+element.getSize());
		
		// fetch the location of the element 
		
		System.out.println("location(point class) of the element :"+element.getLocation());
		
		// fetch the size and loc of the element 
		
		System.out.println(element.getRect().getDimension());
		System.out.println(element.getRect().getPoint());
		
		// fetch the css value of the element 
		
		System.out.println(element.getCssValue("font-size"));
		
		//close the browser 
		
		driver.quit();
		

	}

}
