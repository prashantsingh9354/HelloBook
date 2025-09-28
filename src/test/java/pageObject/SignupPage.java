package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignupPage extends BasePage {

	public SignupPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input_first_name']")
	WebElement  input_FirstName;
	
	public void firstname(String fname) {
		input_FirstName.sendKeys(fname);
	}
	
	@FindBy(xpath="//input[@id='input_last_name']")
	WebElement  input_LastName;
	
	public void lastname(String lname) {
		input_LastName.sendKeys(lname);
	}
	
	@FindBy(xpath="//input[@id='input_your_working_email']")
	WebElement  input_Email;
	
	public void email(String mail) {
		input_Email.sendKeys(mail);
	}
	
	@FindBy(xpath="//input[@id='input_password']")
	WebElement  input_Password;
	
	@FindBy(xpath="//input[@id='input_confirm_password']")
	WebElement  input_ConfirmPassword;
	

	public void password(String pass) {
		input_Password.sendKeys(pass);
		input_ConfirmPassword.sendKeys(pass);
	}
		
	@FindBy(xpath="//input[@id='terms']")
	WebElement  input_Terms;
	
	public void terms() {
		input_Terms.click();
	}
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement  button_Signup;
	
	public void signup() {
		button_Signup.click();
	}
	
	@FindBy(xpath="//div[.='Enter the code']")
	WebElement  logo_code;
	
	public boolean logoDisplayed() {
		try{
			return (logo_code.isDisplayed());
		}catch(Exception e) {
			return false;
		}
	
	
	}

	//button[@aria-label='Show password']//*[name()='svg']
	//button[@aria-label='Show confirm password']//*[name()='svg']
	
	

}
