package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPomPage {
		// declaration 
		@FindBy(id="name")
			private WebElement nameTF;
		@FindBy(id="email")
		private WebElement emailTf;
		@FindBy(id="password")
		private WebElement passTf;
		@FindBy(xpath= "//button[@type=\"submit\"]")
		private WebElement regB;
		
		// initialization
		public  LoginPomPage(WebDriver driver) {
			PageFactory.initElements(driver,this);
		}
		
		//utilization
		public WebElement getName() {
			return nameTF;
		}
		public WebElement getEmail() {
			return emailTf;
		}
		public WebElement getPassTf() {
			return passTf;
		}
			public WebElement getReg() {
				return regB;
			}
		
	}

