package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OnBoardngPage extends BasePage {

	public OnBoardngPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//div[@class='font-semibold text-xl tracking-wide text-center']")
	WebElement logo_onboardingprocess;
	
	public boolean logoDisplayed() {
		try{
			return (logo_onboardingprocess.isDisplayed());
		}catch(Exception e) {
			return false;
		}
	
}
}