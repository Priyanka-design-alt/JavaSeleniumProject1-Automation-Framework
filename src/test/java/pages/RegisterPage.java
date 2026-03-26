package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {

	WebDriver driver;
	
public RegisterPage(WebDriver driver){

		this.driver = driver;

		}	

By homeMenu  = By.xpath("//a[contains(text(),' Home')]");                         
By signup_login = By.xpath("//a[@href = '/login']");
By NewUserSignup_text = By.xpath("//h2[contains(text(),\"New User Signup!\")]");
By nameField = By.xpath("//input[@name='name']");
By emailField = By.xpath("(//input[@name='email'])[2]");
By signupButton = By.xpath("(//button[@type = 'submit'])[2]");
By enterAccountDetails = By.xpath("//b[contains(text(),'Enter Account Information')]");
By titl = By.xpath("//input[@value='Mrs']");
By passwd = By.xpath("//input[@type='password']");
By days = By.xpath("//select[@name='days']");
By months = By.xpath("//select[@name='months']");
By years = By.xpath("//select[@name='years']");
By selectnewslettercheckbox = By.xpath("//input[@id='newsletter']");
By SpecialOfferCheckbox =By.xpath("//label[contains(text(),'Receive special offers from our partners!')]");
By Fname = By.xpath("//input[@id='first_name']");
By Lname = By.xpath("//input[@id='last_name']");
By Compny = By.xpath("//input[@id='company']");
By add1   = By.xpath("//input[@id='address1']");
By add2   = By.xpath("//input[@id='address2']");
By cntry  = By.xpath("//select[@id='country']");
By State  = By.xpath("//input[@id='state']");
By City   = By.xpath("//input[@id='city']");
By zipcd  = By.xpath("//input[@id='zipcode']");
By mobileno = By.xpath("//input[@id='mobile_number']");
By create_acc = By.xpath("(//button[@type='submit'])[1]");
By acc_createdMSG = By.xpath("//b[contains(text(),'Account Created!')]");
By continuebtn = By.xpath("//a[@class='btn btn-primary']");
By registeruserloggedin = By.xpath("//a[contains(text(),' Logged in as ')]");
By deletebttn = By.xpath("//a[contains(text(),' Delete Account')]");
By accdeletemsg = By.xpath("//b[contains(text(),'Account Deleted!')]");
By Continue_btn = By.xpath("//a[@class='btn btn-primary']");
By existinguser_Error = By.xpath("//p[contains(text(),'Email Address already exist!')]");

public void openWebsite(String url) {
	driver.get(url);
}

public boolean isHomePageVisible(){

    return driver.findElement(homeMenu).isDisplayed();

}

public void clickSignup_Loginlink(){

	driver.findElement(signup_login).click();
}

public boolean isNewUserSignupPageVisible() {
	return driver.findElement(NewUserSignup_text).isDisplayed();
}

public void enterName(String name) {
	driver.findElement(nameField).sendKeys(name);
}

public void enterEmail(String email) {
	driver.findElement(emailField).sendKeys(email);
}

public void enterNameAndEmail(String name, String email) {
	driver.findElement(nameField).sendKeys(name);
	driver.findElement(emailField).sendKeys(email);
}

public void User_click_on_signup() {
	driver.findElement(signupButton).click();
}

public boolean isEnterAccountInfoPageVisible() {
	return driver.findElement(enterAccountDetails).isDisplayed();
}

public void Title(String title) {
	driver.findElement(titl).click();
}

public void password(String pswd) {
	driver.findElement(passwd).sendKeys(pswd);
}

public void selectDOB(String day, String month, String year) {
	Select dayDropdown = new Select(driver.findElement(days));
	dayDropdown.selectByVisibleText(day);
	
	Select monthDropdown = new Select(driver.findElement(months));
	monthDropdown.selectByVisibleText(month);
	
	Select yearDropdown = new Select(driver.findElement(years));
	yearDropdown.selectByVisibleText(year);
}

public void UserSelectNewsletter() {
	
	 WebElement checkbox = driver.findElement(By.id("newsletter"));

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,1000)");
	    
	    checkbox.click();
} 

public void SpecialOffer() {
	driver.findElement(SpecialOfferCheckbox).click();
}
public void Firstname(String fname) {
	driver.findElement(Fname).sendKeys(fname);
}

public void Lastname(String lname) {
	driver.findElement(Lname).sendKeys(lname);
}

public void company(String cmpny) {
driver.findElement(Compny).sendKeys(cmpny);
}

public void address(String Add1) {
	driver.findElement(add1).sendKeys(Add1);
}

public void address2(String Add2) {
	driver.findElement(add2).sendKeys(Add2);
}

public void country(String cuntry) {
	Select countryDropdown = new Select(driver.findElement(cntry));
	countryDropdown.selectByVisibleText(cuntry);
}

public void state(String stte) {
	driver.findElement(State).sendKeys(stte);
}

public void city(String cty) {
	driver.findElement(City).sendKeys(cty);
}

public void zipcode(String zpcod) {
	driver.findElement(zipcd).sendKeys(zpcod);
}

public void mobilenumber(String MbNo) {
	driver.findElement(mobileno).sendKeys(MbNo);
}

public void CreateAccount() {
	driver.findElement(create_acc).click();
}

public boolean isAccountCreatedMesgVisible() {
	return driver.findElement(acc_createdMSG).isDisplayed();
}

public void ClickContinueBttn() {
	driver.findElement(continuebtn).click();
}

public boolean isUserLoggedin() {
	return driver.findElement(registeruserloggedin).isDisplayed();
}

public void ClickDeleteBttn() {
	driver.findElement(deletebttn).click();
}

public boolean isUserAccDeleteMsgVisible() {
	return driver.findElement(accdeletemsg).isDisplayed();
}

public void ClickOnContinueBttnAftDelt() {
	driver.findElement(Continue_btn).click();
}

public void ExistingUserName(String ename) {
	driver.findElement(nameField).sendKeys(ename);
}

public void ExistingUserEmail(String eemail) {
	driver.findElement(emailField).sendKeys(eemail);
}

public boolean isExistingUserErrorMesgVisible() {
	return driver.findElement(existinguser_Error).isDisplayed();
}

}



