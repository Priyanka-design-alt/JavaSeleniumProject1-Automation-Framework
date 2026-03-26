package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

WebDriver driver;

public LoginPage(WebDriver driver){

this.driver = driver;

}

By homeMenu  = By.xpath("//a[contains(text(),' Home')]"); 
By loginLink = By.xpath("//a[@href='/login']");
By email = By.name("email");
By password = By.name("password");
By loginBtn = By.xpath("//button[contains(text(),'Login')]");
By login_your_account = By.xpath("//h2[contains(text(),'Login to your account')]");
By login_as_visible = By.xpath("//a[contains(text(),' Logged in as ')]");
By delete_bttn = By.xpath("//a[contains(text(),' Delete Account')]");
By Acc_Delete_Mesg= By.xpath("//b[contains(text(),'Account Deleted!')]");
By incorrect_loginMsg= By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");


public void open_Website(String url) {
	driver.get(url);
}

public boolean isHomePage_Visible() {
	return driver.findElement(homeMenu).isDisplayed();
}

public void click_LoginLink(){

driver.findElement(loginLink).click();

}

public boolean LoginToAccVisible() {
	return driver.findElement(login_your_account).isDisplayed();
}

public void enter_Email(String eml){

driver.findElement(email).sendKeys(eml);

}

public void enter_password(String pass){

driver.findElement(password).sendKeys(pass);

}

public void clickLogin(){
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();

}

public boolean User_Loggedin() {
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	return wait.until(ExpectedConditions.visibilityOfElementLocated(login_as_visible)).isDisplayed();
}

public void clickon_Delete() {
	driver.findElement(delete_bttn).click();
}

public boolean User_AccDeleteMesg() {
	return driver.findElement(Acc_Delete_Mesg).isDisplayed();
}

public void enter_incorrectEmail(String inemail) {
	driver.findElement(email).sendKeys(inemail);
}

public void enter_incorrectpassword(String inpass) {
	driver.findElement(password).sendKeys(inpass);
}

public boolean incorrect_loginMsg() {
	return driver.findElement(incorrect_loginMsg).isDisplayed();
}
}