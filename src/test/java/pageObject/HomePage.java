package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver)
	
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input_your_working_email']")
	WebElement input_Email;
	
	@FindBy(xpath="//input[@id='input_password']")
	WebElement input_password;
	
	@FindBy(xpath="//div[@class='text-nowrap']")
	WebElement button_signin;
	
	@FindBy(xpath="//button[normalize-space()='Sign up']")
	WebElement button_signup;
	
	public void email(String email) {
		input_Email.sendKeys(email);
	}
	
	public void password(String pass) {
		input_password.sendKeys(pass);
	}
	
	public void signin() {
		button_signin.click();
	}
	
	public void signup() {
		button_signup.click();
	}


	
	
	

}
