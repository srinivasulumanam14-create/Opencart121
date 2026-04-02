package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	
		
		@Test(groups={"Regression","Master"})
		public void verify_account_registration ()
		{
			
			logger.info("started the TC001_AccountRegistrationTest");
			try
			{
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			logger.info("clicked MyAccount");
			hp.clickRegister();
			logger.info("clicked Register");
			
			AccountRegistrationPage acrg=new AccountRegistrationPage(driver);
			String pswd=randomeNumber();
			acrg.setfirstname("srinivas");
			acrg.setlastname("m");
			acrg.email(randomeString()+randomeNumber()+"@gmail.com");
			acrg.telephone("12345");
			acrg.password(pswd);
			acrg.passwordcfm(pswd);
			acrg.Agree();
			acrg.continuebutton();
			String cnfmsg=acrg.getconfirmmsg();
			logger.info("Account Registered successfully");
			if(cnfmsg.equals("Your Account Has Been Created!"))
			{
				Assert.assertTrue(true);
			}
			else
			{
				logger.error("Test failed...");
				logger.debug("Debug logs...");
				Assert.assertTrue(false);
			}
			Assert.assertEquals(cnfmsg, "Your Account Has Been Created!");
			}
			catch(Exception e)
			{
			    logger.error("Test failed..");	
			    logger.debug("Debug logs..");
			    Assert.fail();
			}
			logger.info("TC001_AccountRegistrationTest execution finished");
			}
		       
		}
			
			
			
			
		
		
	
	


