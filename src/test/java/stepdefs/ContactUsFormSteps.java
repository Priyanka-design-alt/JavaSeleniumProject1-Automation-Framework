package stepdefs;

import io.cucumber.java.en.*;
import config.DriverFactory;
import pages.ContactUsFormPage;

public class ContactUsFormSteps {

	ContactUsFormPage contactpage = new ContactUsFormPage(DriverFactory.getDriver());
	
@Given ("verify user navigates to {string}")
public void OpenURL(String url) {
	
	contactpage.openurl(url);
}

@When ("verify home page is visible")
public void homepage() {
	boolean status = contactpage.homePage();
}

@And ("verify user click on 'Contact Us' button")
public void ClickContactUs() {
	contactpage.clickcontactusbttn();
	System.out.println("Click on contact us bttn");
}

@Then ("verify 'GET IN TOUCH' is visible")
public void MesgVisible() {
	boolean status = contactpage.GetintouchMesg();
	System.out.println("'GET IN TOUCH' is visible " +status);
}

@And ("enter name, email, subject and message")
public void EnterDetails() {
	contactpage.enterdetails_name("Priya");
	contactpage.enterdetails_email("Priya123@test.com");
	contactpage.enterdetails_subject("Automation Excercise");
	contactpage.enterdetails_message("Hi Welcome to Automation Excercise");
	System.out.println("Details enter ");
}

@And("Click on upload file")
public void FileUpload() {
	contactpage.file_upload();
	System.out.println("file uploaded successfully");
}

@And ("Click on 'Submit' button")
public void ClickOnSubmit() {
	contactpage.clickonsubmit();
	System.out.println("Clicked on submit button");
}

@And ("Click on 'Ok' button")
public void ClickonAlert() {
	contactpage.clickonalert();
	System.out.println("Clicked on ok alert ");
}

@Then("Verify success message 'Success! Your details have been submitted successfully.' is visible")
public void SuccessMesgDisplay() {
	boolean status = contactpage.successmesgdisply();
	System.out.println("success mesg is visible " +status);
}

@And("Click 'Home' button and verify that landed to home page successfully")
public void ClickHomebttn() {
	contactpage.clickhomebtn();
	boolean status = contactpage.Landedtohomepage();
	System.out.println("Landed to home page " +status);
}
}
