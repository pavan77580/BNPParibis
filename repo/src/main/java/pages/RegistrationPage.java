package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {
	public  WebDriver driver;
	public RegistrationPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		}
	@FindBy(linkText="My Account")
	private WebElement Account;
	@FindBy(linkText="Register")
	private WebElement register;
	@FindBy(id="input-firstname")
	private WebElement firstname;
@FindBy(id="input-lastname")
private WebElement lastname;
@FindBy(id="input-email")
private WebElement email;
@FindBy(id="input-telephone")
private WebElement telephone;
@FindBy(id="input-password")
private WebElement password;
@FindBy(id="input-confirm")
private WebElement confirm;
@FindBy(xpath="//input[@name='newsletter']")
private WebElement newsletter;
@FindBy(xpath="//input[@name='newsletter'][@value='0']")
private WebElement newsletterno;
@FindBy(xpath="//input[@type='checkbox']")
private WebElement privacy;

@FindBy(xpath="//input[@type='submit']")
private WebElement continueButton;
@FindBy(xpath="//div[@id='content']/h1")
private WebElement success;
@FindBy(id="content")
WebElement content;
@FindBy(linkText="Continue")
private WebElement Con;
@FindBy(linkText="Edit your account information")
private WebElement edit;
@FindBy(xpath="//input[@name='newsletter']")
private WebElement newsletter1;
@FindBy(xpath="//input[@id='input-firstname']/following::div")
private WebElement EnterfirstName;
@FindBy(xpath="//input[@id='input-lastname']/following::div")
private WebElement EnterLastName;
@FindBy(xpath="//input[@id='input-email']/following::div")
private WebElement EmailInvalid;
@FindBy(xpath="//input[@id='input-telephone']/following::div")
private WebElement EnterTelephoneDetails;
@FindBy(xpath="//input[@id='input-password']/following::div")
private WebElement EnterPasswordCorrectly;
@FindBy(linkText="Continue")
private WebElement conti;
@FindBy(linkText="Subscribe / unsubscribe to newsletter")
private WebElement subscribeyes;
@FindBy(xpath="//input[@name='newsletter']")
private WebElement Yes;
@FindBy(xpath="//input[@name='newsletter'][@value='1']")
private WebElement No;

@FindBy(xpath="//a[text()='Login']")
private WebElement login;


@FindBy(xpath="//a[text()='Continue']")
private WebElement continue1;

@FindBy(linkText="Register")
private WebElement Register2;

@FindBy(xpath="//div[@id='content']/h1")
private WebElement RegisterAccount;

@FindBy(xpath="//div[text()='Password confirmation does not match password!']")
private WebElement wrongPassword;

@FindBy(xpath="//div[text()='E-Mail Address does not appear to be valid!']")
private WebElement invalidemail;

@FindBy(xpath="//input[@id='input-telephone']/following::div")
private WebElement invalidnumber;

public WebElement Account() {
	
	return Account;
	
}


public WebElement register() {
	return register;
	
}
public WebElement firstname() {
	
	return firstname;
	}
public WebElement lastname()
{
	return lastname;
	
}
public WebElement email() {
	return email;
	}
public WebElement telephone() {
	return telephone;
	
}
public WebElement password() {
	return password;
}
public WebElement confirm() {
	return confirm;
	}
public WebElement newsletter() {
	return newsletter;
	
	
}
public WebElement privacy() {
	
	return privacy;
	
}
public WebElement continueButton() {
	return continueButton;
}

public WebElement newsletter1() {
	
	return newsletter1;
	
	
	
}
public String success() {
	
	return success.getText();}
	public String content() {
		
		return content.getText();
		
		
	}
	public WebElement con() {
		return Con;
		}
	
	public boolean edit() {
		
		return edit.isDisplayed();
		
	}

	public String EnterfirstName() {
		return EnterfirstName.getText();
		
	}
	public String EnterLastName() {
		return EnterLastName.getText();
		
	}
	public String  EmailInvalid() {
	return 	EmailInvalid.getText();
	}
	public String EnterTelephoneDetails() {
	return EnterTelephoneDetails.getText();	
		}
	public String EnterPasswordCorrectly() {
		
	return EnterPasswordCorrectly.getText();
	}
public WebElement conti() {
	
	return conti;
	
}
public WebElement subscribeyes() {
	return subscribeyes;
	}

public boolean Yes() {
	return Yes.isSelected();
	}
public WebElement newsletterno() {
	return newsletterno;
	
}
public boolean No() {
	return No.isSelected();
}
public WebElement login() {
	
	return login;
	
	}
public WebElement continue1() {
	
	return continue1;
	
	
}
public WebElement Register2() {
	
	return Register2;
}

public boolean RegisterAccount() {
	
	return RegisterAccount.isDisplayed();
	
	
}
public String wrongPassword() {
	
	return wrongPassword.getText();
	
	
}

public boolean invalidemail() {
	
	return invalidemail.isDisplayed()
;	
	
	
}


public boolean invalidnumber() {
return invalidnumber.isDisplayed();

}



}
