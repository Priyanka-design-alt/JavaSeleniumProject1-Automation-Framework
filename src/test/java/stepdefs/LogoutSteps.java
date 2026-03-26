package stepdefs;

import io.cucumber.java.en.*;
import config.DriverFactory;
import pages.LogoutPage;

public class LogoutSteps {

	LogoutPage logout = new LogoutPage(DriverFactory.getDriver());
	
	@Given("Navigates to {string}")
	public void Open_Browser(String url){

		logout.OpenBrowser(url);
	}

	@When("User landed on home page")
	public void VerifyLogout_Home_Page() {
		
	boolean status = logout.isHome_Page_Visible_Logout();
	System.out.println("Home page visible: " + status);
	}


	@Then("User click on 'Login' button")
	public void click_Login_forLogout(){

		logout.Login_forLogout();

	}

	@And("'Login to your account' should be visible")
	public void verify_LoginAcc_Logout() {
		boolean status = logout.LoginToAcc_Visible_Logout();
		System.out.println("Login to your account is visible" + status);
	}

	@When("Enter valid email and password")

	public void enter_Credentials_Logout(){

		System.out.println("Entering valid email & password");

		logout.enter_validEmail("Trisha@test.com");
		logout.enter_validpassword("Pass12!@");
	}

	@And("User click on the login button")

	public void click_Login_Btn_Logout(){

		logout.Verify_click_Login_Logout();
	}

	@Then ("User logged in and 'Logged in as username' should be visible")
	public void Verify_User_logged_in_Logout() {
		boolean status = logout.User_Logged_in_Logout();
		System.out.println("'Logged in as username' is visible " + status);
	}
	
	@And ("Click 'Logout' button")
	public void click_logout_button() {
		logout.click_logout();
	}
	
	@Then("Verify that user is navigated to login page")
	public void returntoLoginPage() {
		boolean status = logout.returntoLogin_Page();
		System.out.println("After logout Login to your account is visible" + status);
	}
}
