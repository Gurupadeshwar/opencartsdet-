package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups= {"Functional","Smoke","Master"})
	public void verify_account_registration() {
		
	logger.info("****Starting TC001_AccountRegistrationTest*****");
	
	try 
	{
	HomePage hp=new HomePage(driver);
	hp.clickMyAccount();
	logger.info("Clicked on myaccount link");
	hp.clickRegister();
	logger.info("Clicked on register link");
	
	AccountRegistrationPage regpage =new AccountRegistrationPage(driver);
	
	logger.info("Providing customer details");
	regpage.setFirstName(randomeString());
	regpage.setLastName(randomeString());
	regpage.setEmail(randomeString()+"@gmail.com");
	regpage.setTelephone(randomeNumber());
	
	String password=randomeAlphaNumeric();
	
	regpage.setPassword(password);
	regpage.setConfirmPassword(password);
	
	regpage.setPrivacyPolicy();
	regpage.clickContinue();
	
	logger.info("validating expected message");
	String cnfMsg=regpage.getConfirmationMsg();
	Assert.assertEquals(cnfMsg,"Your Account Has Been Created!");
	}
	catch(Exception e)
	{
	    logger.error("Test failed due to exception: " + e.getMessage(), e); // log full stack
	    Assert.fail(e.getMessage()); // pass message so report shows real cause
	}
	logger.info("****Finished TC001_AccountRegistrationTest*****");
}
}
	
	



