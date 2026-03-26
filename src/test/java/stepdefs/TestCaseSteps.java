package stepdefs;

import io.cucumber.java.en.*;
import config.DriverFactory;
import pages.TestCasePage;

public class TestCaseSteps {

	TestCasePage testcase = new TestCasePage(DriverFactory.getDriver());
	
@Given("User landed to {string}")
  public void openurl(String url) {
	  testcase.open_url(url);
}

@When("Home page should visible")
  public void OpnhomePage() {
	boolean status = testcase.Opn_home_pg();
	System.out.println("Home page visible: " + status);
}

@Then("Click on Test Cases button")
   public void OpenTestCaseLink() {
	testcase.opentestcaselink();
}

@And("Verify user is navigated to test case page successfully")
   public void TestCasePageVisible() {
	boolean status = testcase.testcasepagevisible();
	System.out.println("Test case page visible: " + status);
}

}
