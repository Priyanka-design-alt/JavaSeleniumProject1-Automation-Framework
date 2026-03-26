package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage {

WebDriver driver;

public LogoutPage(WebDriver driver)
{

this.driver = driver;
}

By homeMenu  = By.xpath("//a[contains(text(),' Home')]"); 
By loginLink = By.xpath("//a[@href='/login']");
By email = By.name("email");
By password = By.name("password");
By loginBtn = By.xpath("//button[contains(text(),'Login')]");
By login_your_account = By.xpath("//h2[contains(text(),'Login to your account')]");
By login_as_visible = By.xpath("//a[contains(text(),' Logged in as ')]");
By logout_btn = By.xpath("//a[contains(text(),' Logout')]");
By logout_to_login= By.xpath("//h2[contains(text(),'Login to your account')]");

public void OpenBrowser(String url) {
	driver.get(url);
}

public boolean isHome_Page_Visible_Logout() {
	return driver.findElement(homeMenu).isDisplayed();
}

public void Login_forLogout(){

driver.findElement(loginLink).click();

}

public boolean LoginToAcc_Visible_Logout() {
	return driver.findElement(login_your_account).isDisplayed();
}

public void enter_validEmail(String eml){

driver.findElement(email).sendKeys(eml);

}

public void enter_validpassword(String pass){

driver.findElement(password).sendKeys(pass);

}

public void Verify_click_Login_Logout(){

driver.findElement(loginBtn).click();

}

public boolean User_Logged_in_Logout() {
	return driver.findElement(login_as_visible).isDisplayed();
}

public void click_logout() {
	driver.findElement(logout_btn).click();
}

public boolean returntoLogin_Page() {
	return driver.findElement(logout_to_login).isDisplayed();
}
}