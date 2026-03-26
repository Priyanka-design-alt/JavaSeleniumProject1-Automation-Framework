package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import config.DriverFactory;

public class Hooks {

@Before
public void setup(){
System.out.println("Browser setup started");		

DriverFactory.initDriver();

}

@After
public void teardown() throws InterruptedException {

System.out.println("Browser Closing");

Thread.sleep(5000);   // wait 5 seconds so you can see scroll/click

if(DriverFactory.getDriver()!=null)
DriverFactory.getDriver().quit();

}

}