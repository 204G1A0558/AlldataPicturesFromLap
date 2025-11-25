package com.inkarto.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.inkarto.utilities.ConfigReader;
import com.inkarto.utilities.ExcelUtils;

public class RegisAndLogin {
	WebDriver driver;
	private HomePage hp;
	ExcelUtils exe=new ExcelUtils("Inkarto.xlsx");

	public RegisAndLogin(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		hp=new HomePage(driver);
	}
	
	@FindBy(xpath = "//div[@class='notification--error-message']//li")
	WebElement errorMsg;
	@FindBy(xpath = "//div[@class='m-header__right']//a[@class='m-header__account']")
	WebElement accountLogo;
	@FindBy(xpath = "//div[@class='container-fluid']//h1")
	WebElement loginName;
	@FindBy(xpath = "//input[@type='email' and @name='customer[email]']")
	WebElement emailId2;
	@FindBy(xpath = "//input[@type='password' and @name='customer[password]']")
	WebElement pass2;
	@FindBy(xpath = "//button[contains(text(),'Sign In')]")
	WebElement loginBtn;
	@FindBy(xpath="//div[@class='notification show success']")
	WebElement notificationMsg;
	@FindBy(xpath = "//div[@class='m-account__greeting']")
	WebElement greet;
	
	
	public void loginValidation(WebDriver driver)
	{
		//hp.registration(driver);
		if (errorMsg.isDisplayed()) {
			
			accountLogo.click();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true)", loginName);
			emailId2.sendKeys(ConfigReader.getProperty("RegEmailId"));
			pass2.sendKeys(ConfigReader.getProperty("RegPassword"));
			loginBtn.click();
			System.out.println("Successfully Logged in\n"+notificationMsg.getText());
		}
		else
		{
			driver.navigate().to(exe.getCellData("Sheet1", 1, 0));
			accountLogo.click();
			System.out.println(greet.getText());
		}
	}
}
