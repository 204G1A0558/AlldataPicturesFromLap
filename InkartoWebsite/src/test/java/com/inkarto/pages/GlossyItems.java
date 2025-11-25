package com.inkarto.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.inkarto.utilities.JsonWriterUtil;

public class GlossyItems {
	
	
	WebDriver driver;
	private HomePage hp;
	JavascriptExecutor js;

	public GlossyItems(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		hp=new HomePage(driver);
	}
	
	@FindBy(xpath = "//button//span[text()='Load More']")
	WebElement loadMoreBtn;
	@FindBy(xpath = "//div[@id='CollectionProductGrid']//div[contains(@class,'collection-products')]/div//div[contains(@class,'content')]//a")
	List<WebElement> productList;
	
	




	public void scrollToLoadMore() {
		//hp.glossyItems(driver);
		 js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", loadMoreBtn);
		
	}



	public void printListGlossySpray() {
		// TODO Auto-generated method stub
		List<String> glossyList = new ArrayList<>();
		for (WebElement ele : productList) {
			if (ele.getText().contains("Glossy")) {
				glossyList.add(ele.getText());
				//System.out.println(ele.getText());
				
			}
			
		}
		JsonWriterUtil.writeListToJsonFile(".\\src\\test\\resources\\output\\glossy.json", glossyList); 
		
	}

}
