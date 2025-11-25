package com.inkarto.pages;

import java.io.IOException;
import java.util.List;

import org.json.simple.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.inkarto.utilities.ConfigReader;
import com.inkarto.utilities.ExcelUtils;
import com.inkarto.utilities.JsonWriterUtil;

public class HomePage {
	WebDriver driver;
	static String parentWindow;
	String sheet = "Sheet1";
	ExcelUtils exe = new ExcelUtils("Inkarto.xlsx");

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@aria-label='Search']")
	WebElement searchButton;
	@FindBy(xpath = "//input[@aria-label='Search products' and @type='search']")
	WebElement searchBar;
	@FindBy(xpath = "//div[@class='m:flex']//button[ @type='submit']")
	WebElement searchIcon;
	@FindBy(xpath = "//ul[@class='m-menu']/li//a[@class='m-menu__link m-menu__link--main']")
	List<WebElement> mainMenuCategories;
	@FindBy(xpath = "//ul[@class='m-menu']//a[contains(@href,'unique')]//..//div//li[@class='m-sub-menu__item m-sub-menu__item--level-1']/a")
	List<WebElement> subMenuCategories;
	@FindBy(xpath = "//li[contains(@class,'level-1')]//a[contains(text(),'Sticky Notes')]//..//div//a")
	List<WebElement> stickyNotesMenu;
	@FindBy(xpath = "//ul[@class='m-menu']/li//a[contains(text(),'Craft ') ]//..//div//ul//li[@class='m-sub-menu__item m-sub-menu__item--level-1']//a[contains(text(),'Papers')]")
	List<WebElement> craftMaterialMenu;

	@FindBy(xpath = "//div[@class='block-text rte']/p[contains(text(),'Ganpati')]")
	WebElement scrollElementForCWS;
	@FindBy(xpath = "//div[contains(@class,'block-our_store ')]//h3")
	WebElement cwu;
	@FindBy(xpath = "//div[@class='block-text rte']/p[contains(text(),'Trade')]")
	WebElement tradeName;
	@FindBy(xpath = "//div[@class='block-text rte']/p[contains(text(),'Inkarto')]")
	WebElement brandName;
	@FindBy(xpath = "//div[@class='block-text rte']/p[contains(text(),'27AACHA1185L1ZB')]")
	WebElement gst;
	@FindBy(xpath = "//div[@class='block-text rte']/p[contains(text(),'Ganpati')]")
	WebElement headquaters;
	@FindBy(xpath = "//div[@class='block-text rte']/p[contains(text(),'919429692701')]")
	WebElement reachOut;

	@FindBy(xpath = "//div[@class='container-full']//a[contains(@href,'facebook')]//span")
	WebElement facebookFollowers;
	@FindBy(xpath = "//div[@class='container-full']//a[contains(@href,'instagram')]//span")
	WebElement instagramFollowers;
	@FindBy(xpath = "//div[@class='container-full']//div[contains(@class,'justify-center')]/span/b")
	WebElement customerRating;
	@FindBy(xpath = "//ul[@class='m-menu']//a[contains(text(),'Craft')]//..//div//li[@class='m-sub-menu__item m-sub-menu__item--level-1']/a[contains(text(),'Papers')]//..//div//a")
	List<WebElement> papersMenu;

	@FindBy(xpath = "//div[@class=\"m-header__menu\"]//a[contains(text(),'Art Supplies')]")
	WebElement productsMenu;
	@FindBy(xpath = "//div[@class='m-mega-menu m-gradient m-color-default']//a[@href='/collections/paints-buy-online']")
	WebElement paintsMenu;
	@FindBy(xpath = "//ul[@class='m-sub-menu m-sub-menu--level-2']//a[@href='/collections/spray-paint-buy-online']")
	WebElement waterColourOption;

	@FindBy(xpath = "//input[@name='contact[email]']")
	WebElement email;
	@FindBy(xpath = "//button[@name='commit']")
	WebElement subscribe;

	@FindBy(xpath = "//div[@class='m-header__right']//a[@href='/pages/wishlist']")
	WebElement wishlist;

	@FindBy(xpath = "//div[@class='m-product-card__action m-product-card__action--top m:hidden md:m:flex']")
	List<WebElement> items;

	@FindBy(xpath = "//div[@class='m-header__right']//a[@class='m-header__account']")
	WebElement accountLogo;
	@FindBy(xpath = "//a[@class='m-button m-button--primary']")
	WebElement regBtn;

	@FindBy(xpath = "//input[@placeholder='First Name']")
	WebElement fname;
	@FindBy(xpath = "//input[@placeholder='Last Name']")
	WebElement Lname;
	@FindBy(xpath = "//input[@placeholder='Email']")
	WebElement emailId;
	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement pass;
	@FindBy(xpath = "//button[contains(text(),'Register')]")
	WebElement regbtn2;
	@FindBy(xpath = "//div[@class='container-fluid']//h1")
	WebElement loginName;

	@FindBy(xpath = "//h1[contains(text(),\"files\")]")
	WebElement files;
	@FindBy(xpath = "//h1[contains(text(),\"lippen art\")]")
	WebElement lippenArt;
	@FindBy(xpath = "//li[contains(text(),\"email\")]")
	WebElement errorMsg;
	@FindBy(xpath = "//h2[contains(text(),\"Special\")]")
	WebElement specialDeals;
	@FindBy(xpath = "//h1[contains(text(),\"Spray\")]")
	WebElement sprayContains;

	// Getting the Followers for Inkarto
	public void getFollowers() {
		JSONObject followerData = new JSONObject();

	    followerData.put("InstagramFollowers", instagramFollowers.getText());
	    followerData.put("FacebookFollowers", facebookFollowers.getText());
	    followerData.put("CustomerRating", customerRating.getText());

	    JsonWriterUtil.writeJsonToFile(".\\src\\test\\resources\\output\\Followers.json", followerData);
	}

//Clicking on the search icon on inkarto
	public void clickOnsearch() {
		searchButton.click();

	}

	// Provide data to Search
	public void SearchForData() {
		searchBar.sendKeys(exe.getCellData(sheet, 1, 1));
		searchIcon.click();

	}

//Check weather files displayed or not
	public boolean isDisplayfiles() {
		return files.isDisplayed();
	}

//check weather insta followers display or not
	public boolean display() {
		return instagramFollowers.isDisplayed();
	}

//hovering mouse on the sationary
	public void mousehover() {
		Actions act = new Actions(driver);
		System.out.println("StickyNotes Menu: ");
		for (WebElement ele : mainMenuCategories) {
			if (ele.getText().equalsIgnoreCase("Stationery")) {
				act.moveToElement(ele).perform();
			}
		}

	}

//mouse hover on submenu stckynotes
	public void subMenuHover() {
		Actions act = new Actions(driver);
		for (WebElement e : subMenuCategories) {
			if (e.getText().equalsIgnoreCase("Sticky Notes")) {
				act.moveToElement(e).perform();
			}
		}

	}

	// printing the list of sticky notes
	public void printList() {

		for (WebElement ee : stickyNotesMenu) {
			// System.out.println(ee.getText());
		}
	}

	// adding elements from home to wishlist
	public void addToWishlist(WebDriver driver) {
		int i = 1;
		driver.navigate().to(exe.getCellData(sheet, 1, 0));
		for (WebElement ele : items) {
			if (i > 10) {
				break;
			}
			Actions act = new Actions(driver);
			act.scrollToElement(ele).build().perform();
			ele.click();
			i++;
		}

	}

//hovering mouse on to craft elements
	public void craftMOuseHOver() {
		Actions act = new Actions(driver);
		for (WebElement ele : mainMenuCategories) {
			if (ele.getText().equalsIgnoreCase("Craft Material")) {
				act.moveToElement(ele).perform();
			}
		}

	}

//hovering mouse onto the submenu
	public void craftSubMneu() {
		Actions act = new Actions(driver);
		for (WebElement e : craftMaterialMenu) {
			if (e.getText().equalsIgnoreCase("Papers")) {
				act.moveToElement(e).perform();
			}
		}

	}

//checking the quelling papers available or not
	public void qulliPaperPresent() throws IOException {
		String str = "Qilling papers is present";
		for (WebElement ee : papersMenu) {
			if (ee.getText().equalsIgnoreCase("Qilling Paper")) {
				// System.out.println("Qiling paper option is present");

				exe.setCellData(sheet, 1, 3, str);
			}
		}

	}

//scroll to fotter to get Connect with us
	public void scrollToConnect() {
		Actions act = new Actions(driver);
		act.scrollToElement(scrollElementForCWS).perform();

	}

//printing details of connect with us to json
	public void printDetails() {
		JSONObject details = new JSONObject();

		details.put("ConnectWithUs", cwu.getText());
		details.put("TradeName", tradeName.getText());
		details.put("BrandName", brandName.getText());
		details.put("GST", gst.getText());
		details.put("Headquarters", headquaters.getText());
		details.put("ReachOut", reachOut.getText());

		JsonWriterUtil.writeJsonToFile(".\\src\\test\\resources\\output\\connectWithUs.json", details);
	}

	// scroll to lets get in touch
	public void scrollToLetsGetInTouch() {
		Actions act = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 5000);");
		act = new Actions(driver);
		act.scrollToElement(subscribe).perform();

		js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 5000);");
		email.clear();
	}

//Entering email 
	public void enterEmail() {
		email.sendKeys(ConfigReader.getProperty("emailId"));
	}

//click on subscribe
	public void clickSubscribe() {
		subscribe.click();

	}

//printing the error message for invalid text in email box
	public void errorMessageSbuscribe() throws IOException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 4000);");
		String validationMessage = (String) js.executeScript("return arguments[0].validationMessage;", email);
		// System.out.println(validationMessage);
		exe.setCellData(sheet, 1, 4, validationMessage);
	}

	// sending data lippen art to search
	public void sendDataToSearch() {
		searchBar.sendKeys(exe.getCellData(sheet, 1, 2));
		searchIcon.click();
	}

//cheking weather page is displayed or not
	public boolean isDisplayLippenArt() {
		// TODO Auto-generated method stub
		return lippenArt.isDisplayed();
	}

	// slick on account logo on inkarto
	public void clickAccountLogo() {
		accountLogo.click();
	}

//scroll to register button
	public void scrollToRegBtn() {

		Actions act = new Actions(driver);
		act.scrollToElement(regBtn).perform();
	}

//click on it
	public void clickOnRegBtn() {
		regBtn.click();

	}

//give the credentials
	public void enterCredentials() {
		fname.sendKeys(ConfigReader.getProperty("Fname"));
		Lname.sendKeys(ConfigReader.getProperty("Lname"));
		emailId.sendKeys(ConfigReader.getProperty("RegEmailId"));
		pass.sendKeys(ConfigReader.getProperty("RegPassword"));
	}

//click on register
	public void clickRegsterBtn() {
		Actions act1 = new Actions(driver);
		act1.scrollToElement(regbtn2).build().perform();
		regbtn2.click();
	}

	// if exist gives the error message
	public String getErrorMessage() {
		// TODO Auto-generated method stub
		return errorMsg.getText();
	}

//mouse hover to the suppliers
	public void hoverArtSuppplies() {
		Actions act = new Actions(driver);
		act.moveToElement(productsMenu).build().perform();
	}

//go to sub menu paints
	public void hoverPaintsSubMneu() {
		// TODO Auto-generated method stub
		Actions act = new Actions(driver);
		act.moveToElement(paintsMenu).build().perform();

	}

//click on spray of list of paints
	public void clickOnSpray() {
		Actions act = new Actions(driver);
		act.moveToElement(waterColourOption).click().perform();

	}

//scroll to special deals on home
	public void scrolltoSpecialDeals() {
		Actions act = new Actions(driver);
		act.moveToElement(specialDeals);

	}

//after ading list u click logo of wishList on inkarto
	public void clickWishList() {
		wishlist.click();

	}

//check weather the spray page display or not
	public boolean displaySparyPaints() {
		// TODO Auto-generated method stub
		return sprayContains.isDisplayed();
	}

}
