package com.inkarto.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.inkarto.utilities.JsonWriterUtil;

public class BlinderClips {
	private WebDriver driver;
	private HomePage hp;
	JavascriptExecutor  js;

	public BlinderClips(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		hp=new HomePage(driver);
	}
	
	@FindBy(xpath = "//input[@value='Binder Clips & Pins']")
	WebElement binderClipsCheckBox;
	@FindBy(xpath = "//a[@class='m-product-card__name']")
	List<WebElement> results;
	
	
	


	public void scrollTocheckBoxBinderClips() {
		//hp.getBinderClips();
		js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		js.executeScript("arguments[0].click();", binderClipsCheckBox);
		
	}



	public void printBinderClips() {
	    js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 2000);");

	    List<String> binderClips = new ArrayList<>();
	    for (WebElement ele : results) {
	    	binderClips.add(ele.getText());
	    }

	    JsonWriterUtil.writeListToJsonFile(".\\src\\test\\resources\\output\\BinderClips.json", binderClips); 
	}


}
