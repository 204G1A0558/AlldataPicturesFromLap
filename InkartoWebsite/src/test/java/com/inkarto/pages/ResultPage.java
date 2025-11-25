//package com.inkarto.pages;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//
//public class ResultPage {
//	private WebDriver driver;
//	static String parentWindow;
//	private HomePage hp;
//
//	public ResultPage(WebDriver driver) {
//		this.driver = driver;
//		PageFactory.initElements(driver, this);
//		hp=new HomePage(driver);
//	}
//	@FindBy(xpath = "//button//span[text()='Load More']")
//	WebElement loadMoreBtn;
//	@FindBy(xpath = "//div[@id='CollectionProductGrid']//div[contains(@class,'collection-products')]/div//div[contains(@class,'content')]//a")
//	List<WebElement> productList;
//	@FindBy(xpath = "//input[@value='Binder Clips & Pins']")
//	WebElement binderClipsCheckBox;
//	@FindBy(xpath = "//a[@class='m-product-card__name']")
//	List<WebElement> results;
//	@FindBy(xpath = "//label[@for='Filter-Availability-1']//span[@class='m-facet--product-count']")
//	WebElement stockAvaliable;
//	@FindBy(xpath = "//price-range//input[@name='filter.v.price.gte']")
//	WebElement minPrice;
//	@FindBy(xpath = "//price-range//input[@name='filter.v.price.lte']")
//	WebElement maxPrice;
//	@FindBy(xpath = "//div[@class='m-product-card__info']//a[@class='m-product-card__name']")
//	List<WebElement> itemsOfWishList;
//	@FindBy(xpath = "//input[@type='email' and @name='customer[email]']")
//	WebElement emailId2;
//	@FindBy(xpath = "//input[@type='password' and @name='customer[password]']")
//	WebElement pass2;
//
//	@FindBy(xpath = "//button[contains(text(),'Sign In')]")
//	WebElement loginBtn;
//	@FindBy(xpath = "//div[@class='m-account__greeting']")
//	WebElement greet;
//	@FindBy(xpath = "//div[@class='notification--error-message']//li")
//	WebElement errorMsg;
//	@FindBy(xpath="//div[@class='notification show success']")
//	WebElement notificationMsg;
//	@FindBy(xpath = "(//a[@href='/account'])[1]")
//	WebElement accountLogo;
//	@FindBy(xpath = "//div[@class='container-fluid']//h1")
//	WebElement loginName;
//	public void printingGlossyItems(WebDriver driver)
//	{
//		hp.glossyItems(driver);
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].scrollIntoView(true)", loadMoreBtn);
//		List<String> glossyList = new ArrayList<>();
//		for (WebElement ele : productList) {
//			if (ele.getText().contains("Glossy")) {
//				glossyList.add(ele.getText());
//				System.out.println(ele.getText());
//			}
//		}
//		System.out.println("No of GLOSSY items: " + glossyList.size());
//	}
//	
//	public void printingBinderClips()
//	{
//		hp.getBinderClips();
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,500)");
//		js.executeScript("arguments[0].click();", binderClipsCheckBox);
//		js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 2000);");
//		System.out.println("No of Binder clip items: " + results.size());
//		for (WebElement ele : results) {
//			System.out.println(ele.getText());
//		}
//	}
//	
//	public void printingLippanArts()
//	{
//		hp.getLippanArts();
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		//js.executeScript("window.scrollBy(0,300)");
//		Actions act=new Actions(driver);
//		act.scrollToElement(stockAvaliable).perform();;
//		if (stockAvaliable.isEnabled()) {
//			System.out.println("Stock is Available");
//		}
//		js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 2000);");
//		minPrice.sendKeys("150");
//		maxPrice.sendKeys("200");
//		js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 4000);");
//		System.out.println("No of lippan art items: " + results.size());
//		for (WebElement ele : results) {
//			System.out.println(ele.getText());
//		}
//	}
//	
//	public void printingWishList(WebDriver driver)
//	{
//		hp.addToWishlist(driver);
//		System.out.println("No of WishList items: " + itemsOfWishList.size());
//		WebElement sub = driver.findElement(By.xpath("//button[@name='commit']"));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].scrollIntoView(true);", sub);
//		boolean click = false;
//		while (true) {
//			for (WebElement ele : itemsOfWishList) {
//				System.out.println(ele.getText());
//				click = true;
//			}
//			if(click==true)
//			{
//				break;
//			}
//		}
//	}
//	
//	public void loginValidation(WebDriver driver)
//	{
//		hp.registration(driver);
//		if (errorMsg.isDisplayed()) {
//			
//			accountLogo.click();
//			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript("arguments[0].scrollIntoView(true)", loginName);
//			emailId2.sendKeys("laddu@12.com");
//			pass2.sendKeys("laddu@123");
//			loginBtn.click();
//			System.out.println("Successfully Logged in\n"+notificationMsg.getText());
//		}
//		else
//		{
//			driver.navigate().to("https://inkarto.com/");
//			accountLogo.click();
//			System.out.println(greet.getText());
//		}
//	}
//
//}
