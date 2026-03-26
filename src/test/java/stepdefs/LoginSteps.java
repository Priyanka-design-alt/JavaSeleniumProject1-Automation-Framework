package stepdefs;

import io.cucumber.java.en.*;
import config.DriverFactory;
import pages.LoginPage;

public class LoginSteps {

LoginPage login = new LoginPage(DriverFactory.getDriver());

@Given("User navigates {string}")
public void open_Site(String url){

	login.open_Website(url);
}

@When("User on home page")
public void Verify_HomePage() {
	
boolean status = login.isHomePage_Visible();
System.out.println("Home page visible: " + status);
}


@Then("User click on 'Signup_Login' button")
public void click_Login(){

login.click_LoginLink();

}

@And("User can view 'Login to your account'")
public void verifyLoginAcc() {
	boolean status = login.LoginToAccVisible();
	System.out.println("Login to your account is visible" + status);
}

@When("User enters correct email and password")

public void enterCredentials(){

	System.out.println("Entering name and email");

	 login.enter_Email("Priya123@test.com");
	 login.enter_password("Pass12!@");
}

@And("User clicks login button")

public void clickLoginBtn(){

login.clickLogin();
}

@Then ("User logged in and 'Logged in as username' is visible")
public void Verify_User_loggedin() {
	boolean status = login.User_Loggedin();
	System.out.println("'Logged in as username' is visible " + status);
}

@When ("User Click 'Delete Account' button")
public void Verify_Userclickondelete () {
	login.clickon_Delete();
}

@Then ("User 'ACCOUNT DELETED!' is visible")
public void Verify_UserAcctDeleteMesg() {
	boolean status = login.User_AccDeleteMesg();
	System.out.println("User Acc delete mesg is visible " + status);
}

@When ("User enters incorrect email and password")
public void incorrect_email_pass() {
	System.out.println("Entering incorrect email and password");

	 login.enter_incorrectEmail("Priya1@test.com");
	 login.enter_incorrectpassword("Pass12!@");
}

@And("User should see error 'Your email or password is incorrect!'")
public void Verify_incorrect_loginMsg() {
	boolean status = login.incorrect_loginMsg();
	System.out.println("Your email or password is incorrect! " + status);
}
}