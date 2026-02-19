package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
	
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//input[@placeholder='First Name']")
	WebElement txtFirstname;
	
	@FindBy(xpath = "//input[@placeholder='Last Name']")
	WebElement txtLastName;
	
	@FindBy(xpath = "//input[@placeholder='E-Mail']")
	WebElement txtEmail;
	
	@FindBy(xpath = "//input[@placeholder='Telephone']")
	WebElement txtTelephone;
	
	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement txtPassword;
	
	@FindBy(xpath = "//input[@placeholder='Password Confirm']")
	WebElement txtCnfrmPassword;
	
	@FindBy(xpath = "//input[@name='agree']")
	WebElement agreeCheckbox;
	
	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continueBtn;
	
	@FindBy(xpath = "//h1[text()='Your Account Has Been Created!']")
	WebElement confirmationMsg;
	
	public void setFirstName(String firstname) {
		txtFirstname.sendKeys(firstname);
	}
	
	public void setLastName(String lastname) {
		txtLastName.sendKeys(lastname);
	}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	
	public void settelephone(String phoneNum) {
		txtTelephone.sendKeys(phoneNum);
	}
	
	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}
	
	public void setConfrmPassword(String pwd) {
		txtCnfrmPassword.sendKeys(pwd);
	}
	
	public void setPrivacyPolicy() {
		agreeCheckbox.click();
	}
	
	public void clickContinue() {
		continueBtn.submit();
	}
	
	public String confirmationMsg() {
		try {
			return (confirmationMsg.getText());
		}catch(Exception e) {
			return (e.getMessage());
		}
	}

}
