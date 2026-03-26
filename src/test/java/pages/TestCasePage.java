package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestCasePage {

	WebDriver driver;
	
  public TestCasePage(WebDriver driver) {
	this.driver = driver;
  }
  
  By homeMenu  = By.xpath("//a[contains(text(),' Home')]"); 
  By testcaselink = By.xpath("//a[contains(text(),' Test Cases')]");
  By testcasepage = By.xpath("//*[text()='Test Cases']");
  
  public void open_url(String url) {
	driver.get(url);
  }
  
  public boolean Opn_home_pg() {
	  return driver.findElement(homeMenu).isDisplayed();
  }
  
  public void opentestcaselink() {
	  driver.findElement(testcaselink).click();
  }
  
  public boolean testcasepagevisible() {
	  return driver.findElement(testcasepage).isDisplayed();
  }
}
