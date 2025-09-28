package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.OnBoardngPage;
import testBase.BaseClass;

public class TC_025 extends BaseClass{
	
	@Test
	public void Login_trailingspaces()	
	{
			try{
				HomePage hp=new HomePage(driver);
				hp.email("       "+p.getProperty("email")+"    ");
				hp.password(p.getProperty("pwd"));
				hp.signin();
			
				OnBoardngPage ob=new OnBoardngPage(driver);
				boolean target=ob.logoDisplayed();
				Assert.assertTrue(target);
			}
			catch(Exception e) {
				Assert.fail();;
			}
		}

}
