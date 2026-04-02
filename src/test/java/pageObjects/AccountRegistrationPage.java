package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement firstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement lastname;

	@FindBy(xpath="//input[@id='input-email']")
	WebElement email;

	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement telephone;

	@FindBy(xpath="//input[@id='input-password']")
	WebElement password;

	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement passwordconfirm;

	@FindBy(xpath="//label[normalize-space()='Yes']")
	WebElement subscribe;

	@FindBy(xpath="//input[@name='agree']")
	WebElement ConditionsAgree;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement continuebtn;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement confirmationmessage;
	
	public void setfirstname(String fname)
	{
		firstname.sendKeys(fname);
	}
	
	public void setlastname(String lname)
	{
		lastname.sendKeys(lname);
	}
	
	public void email(String eml)
	{
		email.sendKeys(eml);
	}
	 
	public void telephone(String tlp)
	{
		telephone.sendKeys(tlp);
	}
	
	public void password(String pswd)
	{
		password.sendKeys(pswd);
	}
	
	public void passwordcfm(String pswdcfm)
	{
		passwordconfirm.sendKeys(pswdcfm);
	}
	
	public void subscribtion()
	{
		subscribe.click();
	}
	
	public void Agree()
	{
		ConditionsAgree.click();
	}
	
	public void continuebutton()
	{
		continuebtn.click();
	}
	
	public String getconfirmmsg(){
	try{
		return(confirmationmessage.getText());
	}catch (Exception e) {
		return (e.getMessage());
	}
	
	
	}
}
