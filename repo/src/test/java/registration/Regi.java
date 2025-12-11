package registration;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import baseTest.BaseTest;
import pages.RegistrationPage;
import utilites.CommonUtilites;

public class Regi extends BaseTest {
	@Ignore
	  @Test(priority=0,groups= {"smoke"},invocationCount=10)
	  public void RegistartionWithValidCredentials() {
		
		  RegistrationPage page=new RegistrationPage(driver);
		  page.Account().click();
		  page.register().click();
		  page.firstname().sendKeys("Reddy pavan");
		  page.lastname().sendKeys("Sajala");
		  page.email().sendKeys(CommonUtilites.GenerateBrandNewEmail());
		  page.telephone().sendKeys("8639059460");
		  page.password().sendKeys("Hanu123");
		  page.confirm().sendKeys("Hanu123");
		  page.newsletter().click();
		  page.privacy().click();
		  page.continueButton().click();
		  String ActualMessage = page.success();
			 Assert.assertTrue(ActualMessage.contains("Your Account Has Been Created!"));
	 String propertydetails1="Congratulations! Your new account has been successfully created!";
	String propertydetails2="You can now take advantage of member privileges to enhance your online shopping experience with us.";
	String propertydetails3="If you have ANY questions about the operation of this online shop, please e-mail the store owner."	;	 
	String prpoertydetails4="A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please contact us.";	 	  
		  	  Assert.assertTrue(page.content().contains(propertydetails1));
		  	  Assert.assertTrue(page.content().contains(propertydetails2));
		  	  Assert.assertTrue(page.content().contains(propertydetails3));
		  	  Assert.assertTrue(page.content().contains(prpoertydetails4));
		page.con().click();
		Assert.assertTrue(page.edit());}
	  @Ignore
	  @Test(priority=1,groups={"sanity"})
	  public void RegistrationWithinvalidCredentials() {
		  
		  RegistrationPage page=new RegistrationPage(driver);
		  page.Account().click();
		  page.register().click();
		  page.firstname().sendKeys("Reddy pavan");
		  page.lastname().sendKeys("Sajala");
		  page.email().sendKeys("pavanhanuman@gmail.com");
		  page.telephone().sendKeys("8639059469");
		  page.password().sendKeys("Hanu123");
		  page.confirm().sendKeys("Hanu123");
		  page.newsletter().click();
		  page.continueButton().click();
		  String ActualMessage = page.success();
			 Assert.assertTrue(ActualMessage.contains("Your Account Has Been Created!"));
	 String propertydetails1="Congratulations! Your new account has been successfully created!";
	String propertydetails2="You can now take advantage of member privileges to enhance your online shopping experience with us.";
	String propertydetails3="If you have ANY questions about the operation of this online shop, please e-mail the store owner."	;	 
	String prpoertydetails4="A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please contact us.";	 	  
		  	  Assert.assertTrue(page.content().contains(propertydetails1));
		  	  Assert.assertTrue(page.content().contains(propertydetails2));
		  	  Assert.assertTrue(page.content().contains(propertydetails3));
		  	  Assert.assertTrue(page.content().contains(prpoertydetails4));
		page.con().click();
		Assert.assertTrue(page.edit());
		 // WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		 // wait.until(ExpectedConditions.visibilityOf(page.success));
 }
	  @Ignore
	  @Test(priority=2,groups= {"smoke"})
	  public void RegistrationWithWithOutCredentials() throws InterruptedException {
		  RegistrationPage page=new RegistrationPage(driver);
		  page.Account().click();
		  page.register().click();
		  page.firstname().sendKeys(" ");
		  page.lastname().sendKeys(" ");
		  page.email().sendKeys("");
		  page.telephone().sendKeys(" ");
		  page.password().sendKeys(" ");
		  page.confirm().sendKeys(" ");
		  page.newsletter().click();
		  page.continueButton().click();
		  Thread.sleep(10000);
		  String first="First Name must be between 1 and 32 characters!";
		  String Last="Last Name must be between 1 and 32 characters!";
		  String EInvalid="E-Mail Address does not appear to be valid!";
		  String tele="Telephone must be between 3 and 32 characters!";
		  String pas="Password must be between 4 and 20 characters!";
		   Assert.assertTrue(page.EnterfirstName().contains(first));
			Assert.assertTrue(page.EnterLastName().contains(Last));
	  Assert.assertTrue(page.EmailInvalid().contains(EInvalid));
	  Assert.assertTrue(page.EnterTelephoneDetails().contains(tele));
	  Assert.assertTrue(page.EnterPasswordCorrectly().contains(pas));}
	  @Ignore
	  @Test
	  public void clickingNewletter() {
		 RegistrationPage page=new RegistrationPage(driver);
		  page.Account().click();
		  page.register().click();
		  page.firstname().sendKeys("Reddy pavan");
		  page.lastname().sendKeys("Sajala");
		  page.email().sendKeys(CommonUtilites.GenerateBrandNewEmail());
		  page.telephone().sendKeys("8639059460");
		  page.password().sendKeys("Hanu123");
		  page.confirm().sendKeys("Hanu123");
		  page.newsletter().click();
		  page.privacy().click();
		  page.continueButton().click();
		  String ActualMessage = page.success();
			 Assert.assertTrue(ActualMessage.contains("Your Account Has Been Created!"));
	 String propertydetails1="Congratulations! Your new account has been successfully created!";
	String propertydetails2="You can now take advantage of member privileges to enhance your online shopping experience with us.";
	String propertydetails3="If you have ANY questions about the operation of this online shop, please e-mail the store owner."	;	 
	String prpoertydetails4="A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please contact us.";	 	  
		  	  Assert.assertTrue(page.content().contains(propertydetails1));
		  	  Assert.assertTrue(page.content().contains(propertydetails2));
		  	  Assert.assertTrue(page.content().contains(propertydetails3));
		  	  Assert.assertTrue(page.content().contains(prpoertydetails4));
		page.con().click();
		Assert.assertTrue(page.edit());
		  	  	
	}
	  @Ignore
	  @Test
	  public void NewsletterYes() throws Exception {
		  RegistrationPage page=new RegistrationPage(driver);
		  page.Account().click();
		  page.register().click();
		  page.firstname().sendKeys("Reddy pavan");
		  page.lastname().sendKeys("Sajala");
		  page.email().sendKeys(CommonUtilites.GenerateBrandNewEmail());
		  page.telephone().sendKeys("8639059460");
		  page.password().sendKeys("Hanu123");
		  page.confirm().sendKeys("Hanu123");
		  page.newsletter().click();
		  page.privacy().click();
		  page.continueButton().click();
		  String ActualMessage = page.success();
			 Assert.assertTrue(ActualMessage.contains("Your Account Has Been Created!"));
	 String propertydetails1="Congratulations! Your new account has been successfully created!";
	String propertydetails2="You can now take advantage of member privileges to enhance your online shopping experience with us.";
	String propertydetails3="If you have ANY questions about the operation of this online shop, please e-mail the store owner."	;	 
	String prpoertydetails4="A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please contact us.";	 	  
		  	  Assert.assertTrue(page.content().contains(propertydetails1));
		  	  Assert.assertTrue(page.content().contains(propertydetails2));
		  	  Assert.assertTrue(page.content().contains(propertydetails3));
		  	  Assert.assertTrue(page.content().contains(prpoertydetails4));  
		  page.conti().click();
		  Thread.sleep(10000);
		  page.subscribeyes().click();
		  Thread.sleep(10000);
		  Assert.assertTrue(page.Yes());
		  
}
	  @Ignore
	  @Test
	  public void NewsletterNo() throws Exception {
		  
		  RegistrationPage page=new RegistrationPage(driver);
		  page.Account().click();
		  page.register().click();
		  page.firstname().sendKeys("Reddy pavan");
		  page.lastname().sendKeys("Sajala");
		  page.email().sendKeys(CommonUtilites.GenerateBrandNewEmail());
		  page.telephone().sendKeys("8639059460");
		  page.password().sendKeys("Hanu123");
		  page.confirm().sendKeys("Hanu123");
		  page.newsletterno().click();
		  page.privacy().click();
		  page.continueButton().click();
		  String ActualMessage = page.success();
			 Assert.assertTrue(ActualMessage.contains("Your Account Has Been Created!"));
	 String propertydetails1="Congratulations! Your new account has been successfully created!";
	String propertydetails2="You can now take advantage of member privileges to enhance your online shopping experience with us.";
	String propertydetails3="If you have ANY questions about the operation of this online shop, please e-mail the store owner."	;	 
	String prpoertydetails4="A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please contact us.";	 	  
		  	  Assert.assertTrue(page.content().contains(propertydetails1));
		  	  Assert.assertTrue(page.content().contains(propertydetails2));
		  	  Assert.assertTrue(page.content().contains(propertydetails3));
		  	  Assert.assertTrue(page.content().contains(prpoertydetails4));  
		  page.conti().click();
		  Thread.sleep(10000);
		  page.subscribeyes().click();
		  Thread.sleep(10000);
		  Assert.assertTrue(page.No());
	  
		  
	  }
	 

@Ignore
@Test
public void DifferentWaysToRegister() throws InterruptedException {
	
	
	RegistrationPage register1=new RegistrationPage(driver);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	register1.Account().click();
	register1.register().click();
	register1.Account().click();
	register1.login().click();
	register1.continue1();
	register1.Account().click();
	register1.login().click();
	register1.continue1().click();
	Thread.sleep(5000);
	register1.Register2().click();
	
	Thread.sleep(5000);
	
	Assert.assertTrue(register1.RegisterAccount());
	
	//WebDriverWait wait3=new WebDriverWait(driver,Duration.ofSeconds(10));
	//wait3.until(ExpectedConditions.visibilityOfElementLocated(register1.RegisterAccount()));

}
	@Test
	
	public void differentpassword() {

		  RegistrationPage page=new RegistrationPage(driver);
		  page.Account().click();
		  page.register().click();
		  page.firstname().sendKeys("Reddy pavan");
		  page.lastname().sendKeys("Sajala");
		  page.email().sendKeys(CommonUtilites.GenerateBrandNewEmail());
		  page.telephone().sendKeys("8639059461");
		  page.password().sendKeys("Hanu123");
		  page.confirm().sendKeys("Hanu");
		  page.newsletter().click();
		  page.privacy().click();
		  page.continueButton().click();
		String pass="Password confirmation does not match password!";
		Assert.assertTrue(page.wrongPassword().contains(pass));
		
	}
	
	
	@Test
	
	
	public void wrongNumber() throws InterruptedException {

		  RegistrationPage page=new RegistrationPage(driver);
		  page.Account().click();
		  page.register().click();
		  page.firstname().sendKeys("Reddy pavan");
		  page.lastname().sendKeys("Sajala");
		  page.email().sendKeys(CommonUtilites.GenerateBrandNewEmail());
		  page.telephone().sendKeys("8639");
		  page.password().sendKeys("Hanu123");
		  page.confirm().sendKeys("Hanu");
		  page.newsletter().click();
		  page.privacy().click();
		  page.continueButton().click();
		  
		//String wrongemail="E-Mail Address does not appear to be valid!";
		String wrongpassword="Telephone must be between 3 and 32 characters!";
		Thread.sleep(5000);
		
		//Assert.assertTrue(page.invalidemail());
		Assert.assertTrue(page.invalidnumber());
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
}





