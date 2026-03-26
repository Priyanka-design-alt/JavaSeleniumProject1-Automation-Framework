package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUsFormPage {

	WebDriver driver;
	
public ContactUsFormPage(WebDriver driver){

		this.driver = driver;

		}

By homeMenu  = By.xpath("//a[contains(text(),' Home')]");
By contactusbttn = By.xpath("//a[contains(text(),' Contact us')]");
By getintouchMesg = By.xpath("(//h2[@class='title text-center'])[2]");
By name = By.xpath("//input[@name='name']");
By email = By.xpath("//input[@name='email']");
By subject = By.xpath("//input[@name='subject']");
By Message = By.xpath("//textarea[@name='message']");
By fileupload = By.xpath("//input[@name='upload_file']");
By submitbttn = By.xpath("//input[@name='submit']");
By successMesg = By.xpath("//div[@class='status alert alert-success']");
By homexpath = By.xpath("//span[contains(normalize-space(),'Home')]");

public void openurl(String url) {
	driver.get(url);
}

public boolean homePage() {
	return driver.findElement(homeMenu).isDisplayed();
}

public void clickcontactusbttn() {
	driver.findElement(contactusbttn).click();
}

public boolean GetintouchMesg() {
	return driver.findElement(getintouchMesg).isDisplayed();
}

public void enterdetails_name(String nme) {
	driver.findElement(name).sendKeys(nme);
}

public void enterdetails_email(String eml) {
	driver.findElement(email).sendKeys(eml);
}

public void enterdetails_subject(String subj) {
	driver.findElement(subject).sendKeys(subj);
}

public void enterdetails_message(String Mesg) {
	driver.findElement(Message).sendKeys(Mesg);
}

public void file_upload() {
	driver.findElement(fileupload).sendKeys("C:/Users/sachi/OneDrive/Desktop/test_upload.txt");
}

public void clickonsubmit() {
	driver.findElement(submitbttn).click();
}

public void clickonalert() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(500));
	wait.until(ExpectedConditions.alertIsPresent()).accept();

}

public boolean successmesgdisply() {
	return driver.findElement(successMesg).isDisplayed();
}

public void clickhomebtn() {
	driver.findElement(homexpath).click();
}

public boolean Landedtohomepage() {
	return driver.findElement(homeMenu).isDisplayed();
}


}
