package com.inkarto.utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverSetup {
	public static WebDriver driver;
	//public static String url = "https://inkarto.com/";
	public static String browsertype;
	String fileName="Inkarto.xlsx";
	String sheet="Sheet1";
	ExcelUtils exe= new ExcelUtils(fileName);
	
	public DriverSetup() {
		
	}

	public  WebDriver driverInstantiate(String browser) 
	{
		browsertype = browser;
		if (browsertype.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(exe.getCellData(sheet, 1, 0));
		return driver;
	}
//	public WebDriver getDriver() {
//		return driver;
//	}
	public void driverTearDown() 
	{
		driver.quit();
	}

}
