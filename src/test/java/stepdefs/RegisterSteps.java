package stepdefs;

import io.cucumber.java.en.*;
import config.DriverFactory;
import pages.RegisterPage;

public class RegisterSteps {
	
RegisterPage register = new RegisterPage(DriverFactory.getDriver());

@Given("User launches the browser")
public void user_launch_the_browser() {
	System.out.println("Browser already launched from Hooks");
}

@And("User navigates to {string}")
public void openSite(String url){

	register.openWebsite(url);
	
}

@Then("Home page should be visible")
public void VerifyHomePage() {
	
boolean status = register.isHomePageVisible();
System.out.println("Home page visible: " + status);
}

@When("User click on 'SignupLogin' button")
public void ClickSignupLoginlink(){
	register.clickSignup_Loginlink();
}

@Then("'New User Signup!' should be visible")
public void VerifyNewUserSignupPage() {
    boolean status = register.isNewUserSignupPageVisible();
    System.out.println("New User Signup! " + status);
}

@When("User enters name and email address")
public void VerifyUserEnterNameandEmail() {
	
	System.out.println("Entering name and email");
	
	 register.enterName("Testing123");
	 register.enterEmail("Testing123@test.com");
}

@And("User click 'Signup' button")
public void UserClickOnSignup() {
	register.User_click_on_signup();
}

@Then("'ENTER ACCOUNT INFORMATION' should be visible")
public void verifyEnterAccountInfoPage() {
	boolean status = register.isEnterAccountInfoPageVisible();
	System.out.println("ENTER ACCOUNT INFORMATION visible" + status);
}

@When("User fills account details")
public void UserFillAccountDetails() {
	register.Title("Mrs");
	register.password("Pass12!@");
	register.selectDOB("10", "May", "1995");
}

@And("User selects 'Sign up for our newsletter'")
public void VerifyUserSelectNewsletter() {
	
       register.UserSelectNewsletter();
}

@And("User selects 'Receive special offers from our partners!'")
public void VerifySpecialOffer() {
	register.SpecialOffer();
}

@And("User fill address details")
public void VerifyAddressFilled() {
	register.Firstname("Priya");
	register.Lastname("Test");
	register.company("ABC");
	register.address("Unique legacy majestic, Keshav nagar");
	register.address2("Renuka Mata mandir road");
	register.country("India");
	register.state("Maharashtra");
	register.city("Pune");
	register.zipcode("411036");
	register.mobilenumber("9892081549");
}

@And("User click on 'Create Account button'")
public void VerifyCreateAccount() {
	register.CreateAccount();
}

@Then("ACCOUNT CREATED! message should be visible")
public void VerifyAccountCreatedMesg() {
	
	boolean status = register.isAccountCreatedMesgVisible();
	System.out.println("Account creation mesg visible" + status);
}

@When("User click on 'Continue' button")
public void VerifyClickContinueBttn() {
	System.out.println("click on continue button");
	register.ClickContinueBttn();
}

@Then("User should be logged in as 'username'")
public void VerifyUserLoggedin() {
	boolean status = register.isUserLoggedin();
	System.out.println("User Logged in " + status);
}

@When("User click on 'Delete Account' button")
public void VerifyClickDeleteBttn() {
	System.out.println("Hi Delete Button");
	register.ClickDeleteBttn();
	System.out.println("Click Delete Button");
}

@Then("'ACCOUNT DELETED!' message should be visible")
public void VerifyAccDeleteMsg() {
	System.out.println("ACCOUNT DELETED");
	boolean status = register.isUserAccDeleteMsgVisible();
	System.out.println("ACCOUNT DELETED!' message visible " + status);
}

@And("User clicks 'Continue' button")
public void VerifyclickOnContinueBttn() {
	register.ClickOnContinueBttnAftDelt();
	System.out.println("click on continue button after delete");
}

@And("User Enter name and already registered email address")
public void VerifyUserName_Emailexist() {
	
	System.out.println("Entering existing name and email");
	
	 register.ExistingUserName("kriya");
	 register.ExistingUserEmail("testing549@test.com");
}

@Then("Verify error 'Email address already exist!' is visible")
public void ExistingUserError() {
	boolean status = register.isExistingUserErrorMesgVisible();
	System.out.println("Existing user error mesg visible " + status);
}
}