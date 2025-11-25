package com.inkarto.pages;

import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.inkarto.utilities.ConfigReader;
import com.inkarto.utilities.JsonWriterUtil;

public class LippenArt {
	private WebDriver driver;
	private HomePage hp;
	JavascriptExecutor js;
	Actions act;

	public LippenArt(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		hp=new HomePage(driver);
	}
	
	@FindBy(xpath = "//a[@class='m-product-card__name']")
	List<WebElement> results;
	@FindBy(xpath = "//label[@for='Filter-Availability-1']//span[@class='m-facet--product-count']")
	WebElement stockAvaliable;
	@FindBy(xpath = "//price-range//input[@name='filter.v.price.gte']")
	WebElement minPrice;
	@FindBy(xpath = "//price-range//input[@name='filter.v.price.lte']")
	WebElement maxPrice;
	
	



	public void scrolToFilter() {
		act=new Actions(driver);
		act.scrollToElement(stockAvaliable).perform();;
		
	}


	public void checkAvailability() {
		if (stockAvaliable.isEnabled()) { 
			System.out.println("Stock is Available"); 
			} 
		}


	public void setPrice() {
		js=(JavascriptExecutor)driver;
		js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 2000);");
		minPrice.sendKeys(ConfigReader.getProperty("minprice"));
		maxPrice.sendKeys(ConfigReader.getProperty("maxprice"));
		js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 4000);");
	}


	public void printLippenArtProduct() {
		List<String> lippenArtList = new ArrayList<>();
	    for (WebElement ele : results) {
	    	lippenArtList.add(ele.getText());
	    }

	    JsonWriterUtil.writeListToJsonFile(".\\src\\test\\resources\\output\\LippenArt.json", lippenArtList);
	}
	

}
