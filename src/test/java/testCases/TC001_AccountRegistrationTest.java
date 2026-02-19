package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	@Test
	public void verify_account_registration() {
		HomePage hp = new HomePage(driver);
		hp.accountLink();
		hp.registrationLink();
		
		AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
		regPage.setFirstName(randomString().toUpperCase());
		regPage.setLastName(randomString().toUpperCase());
		regPage.setEmail(randomString()+"@gmail.com");
		regPage.settelephone(randomNumber());
		
		String password =  randomAlphaNumeric();
		regPage.setPassword(password);
		regPage.setConfrmPassword(password);
		
		regPage.setPrivacyPolicy();
		regPage.clickContinue();
		String confmMsg = regPage.confirmationMsg();
		Assert.assertEquals(confmMsg, "Your Account Has Been Created!");
		
	}

}
