package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.OnBoardngPage;
import pageObject.SignupPage;
import testBase.BaseClass;

public class TC_007 extends BaseClass {
	
	@Test
	public void signup()
	{
		try {
				HomePage hp=new HomePage(driver);
				hp.signup();
				
				SignupPage sign=new SignupPage(driver);
				sign.firstname(randomStringlong().toUpperCase());
				sign.lastname(randomString().toUpperCase());
				sign.email(randomString()+"@gmail.com");
				
				String password=pwd();
				sign.password(password);
				
				sign.terms();
				sign.signup();
				
				boolean target=sign.logoDisplayed();
				Assert.assertTrue(target);
		}
		catch(Exception e) {
			Assert.fail();
		}
	
	}

}
