package com.inkarto.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.inkarto.utilities.JsonWriterUtil;

public class WishListItems {
	
	WebDriver driver;
	private HomePage hp;

	public WishListItems(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		hp=new HomePage(driver);
	}
	
	@FindBy(xpath = "//div[@class='m-product-card__info']//a[@class='m-product-card__name']")
	List<WebElement> itemsOfWishList;
	
	
	public void printingWishList(WebDriver driver)
	{
		hp.addToWishlist(driver);
		System.out.println("No of WishList items: " + itemsOfWishList.size());
		WebElement sub = driver.findElement(By.xpath("//button[@name='commit']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", sub);
		boolean click = false;
		while (true) {
			for (WebElement ele : itemsOfWishList) {
				System.out.println(ele.getText());
				click = true;
			}
			if(click==true)
			{
				break;
			}
		}
	}

/*
 * List<String> textList = new ArrayList<>();
    for (WebElement ele : results) {
        textList.add(ele.getText());
    }

    JsonWriterUtil.writeListToJsonFile("output/BinderClips.json", textList);
 */
	public void retiveWishList() {
		WebElement sub = driver.findElement(By.xpath("//button[@name='commit']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", sub);
		boolean click = false;
		List<String> wishlist = new ArrayList<>();

		while (true) {
		    for (WebElement ele : itemsOfWishList) {
		        wishlist.add(ele.getText());  // Collect text content
		        click = true;
		    }
		    if (click) {
		        break;
		    }
		}
		JsonWriterUtil.writeListToJsonFile(".\\src\\test\\resources\\output\\wishList.json", wishlist);
		
	}

}
