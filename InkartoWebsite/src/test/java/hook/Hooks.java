package hook;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import com.inkarto.utilities.DriverSetup;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	public static WebDriver driver;
    DriverSetup setup;
    public static String browser;

    @Before
    public void setUp() {
    	browser = Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getParameter("browser");
        setup = new DriverSetup();
        driver = setup.driverInstantiate(browser); // Reads URL from Excel
    }

    @After
    public void tearDown() {
        setup.driverTearDown(); // Quits the browser
    }
}

