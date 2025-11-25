package com.inkarto.pages;

import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.inkarto.utilities.ConfigReader;
import com.inkarto.utilities.ExcelUtils;

public class URLsPage {
	WebDriver driver;
	String parentWindow;
	String sheet = "Sheet1";
	ExcelUtils exe = new ExcelUtils("Inkarto.xlsx");
	public URLsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		parentWindow = driver.getWindowHandle();
	}
	@FindBy(xpath = "//div/ul/li/a[text()='Office Stationery']")
	WebElement scrollElementForSM;
	@FindBy(xpath = "//div[@class='block-text']/div[@class='social-media-links ']/a[@aria-label='Pinterest']")
	WebElement pinterestIcon;
	@FindBy(xpath = "//div[@class='block-text']/div[@class='social-media-links ']/a[@aria-label='300k Followers']")
	WebElement facebookIcon;
	@FindBy(xpath = "//div[@class='block-text']/div[@class='social-media-links ']/a[@aria-label='200k Followers']")
	WebElement instagramIcon;
	@FindBy(xpath = "//div[@class='block-text']/div[@class='social-media-links ']/a[@aria-label='Youtube']")
	WebElement youtubeIcon;
	@FindBy(xpath = "//div[@class='block-text']/div[@class='social-media-links ']/a[@aria-label='Tiktok']")
	WebElement tiktokIcon;
	@FindBy(xpath = "//div[@class='block-text']/div[@class='social-media-links ']/a[@aria-label='Whatsapp']")
	WebElement whatsappIcon;
	
	public void scrollForSM(WebDriver driver) {
		Actions act = new Actions(driver);
		act.scrollToElement(scrollElementForSM).perform();
	}
	public void smPinterest(WebDriver driver) throws IOException {
		pinterestIcon.click();
		String pinterestTitle =ConfigReader.getProperty("Purl");
		Set<String> ids1 = driver.getWindowHandles();
		for (String windowId : ids1) {
			driver.switchTo().window(windowId);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 2000);");
			if (driver.getCurrentUrl().equals(pinterestTitle)) {
				String pinterestUrl = driver.getCurrentUrl();
				
				System.out.println(pinterestUrl);
				exe.setCellData(sheet, 1, 5, pinterestUrl);
			}

		}

	}

	public void smFacebook(WebDriver driver) throws IOException {
		driver.switchTo().window(parentWindow);
		facebookIcon.click();

		String facebookTitle =ConfigReader.getProperty("Fburl");
		Set<String> ids2 = driver.getWindowHandles();
		for (String windowId : ids2) {
			driver.switchTo().window(windowId);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 2000);");
			if (facebookTitle.equals(driver.getTitle())) {
				String facebookUrl = driver.getCurrentUrl();
				System.out.println(facebookUrl);
				exe.setCellData(sheet, 2,5, facebookUrl);
			}

		}

	}

	public void smInstagram(WebDriver driver) throws IOException {
		driver.switchTo().window(parentWindow);
		instagramIcon.click();
		Set<String> ids3 = driver.getWindowHandles();
		for (String windowId : ids3) {
			driver.switchTo().window(windowId);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 2000);");
			if (driver.getCurrentUrl().contains("instagram")) {
				String instagramUrl = driver.getCurrentUrl();
				System.out.println(instagramUrl);
				exe.setCellData(sheet, 3, 5, instagramUrl);
			}

		}
	}

	public void smYoutube(WebDriver driver) throws IOException {
		driver.switchTo().window(parentWindow);
		youtubeIcon.click();
		String youtubeTitle =ConfigReader.getProperty("Yurl");
		Set<String> ids4 = driver.getWindowHandles();
		for (String windowId : ids4) {
			driver.switchTo().window(windowId);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 2000);");
			if (youtubeTitle.equals(driver.getTitle())) {
				String youtubeUrl = driver.getCurrentUrl();
				System.out.println(youtubeUrl);
				exe.setCellData(sheet, 4,5,youtubeUrl );
			}
		}
	}

	public void smTiktok(WebDriver driver) throws IOException {
		driver.switchTo().window(parentWindow);
		tiktokIcon.click();
		String tiktokTitle = ConfigReader.getProperty("Turl");
		Set<String> ids5 = driver.getWindowHandles();
		for (String windowId : ids5) {
			driver.switchTo().window(windowId);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 2000);");
			if (tiktokTitle.equals(driver.getTitle())) {
				String tiktokUrl = driver.getCurrentUrl();
				System.out.println(tiktokUrl);
				exe.setCellData(sheet, 5, 5, tiktokUrl);
			}

		}

	}

	public void smWhatsapp(WebDriver driver) throws IOException {
		driver.switchTo().window(parentWindow);
		whatsappIcon.click();
		String whatsappTitle = ConfigReader.getProperty("Wurl");
		Set<String> ids6 = driver.getWindowHandles();
		for (String windowId : ids6) {
			driver.switchTo().window(windowId);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 2000);");
			if (whatsappTitle.equals(driver.getTitle())) {
				String whatsappUrl = driver.getCurrentUrl();
				System.out.println(whatsappUrl);
				exe.setCellData(sheet, 6, 5, whatsappUrl);
			}
		}
	}
	public void gettingAllSocialMediaURLs(WebDriver driver) throws IOException {
		scrollForSM(driver);
		smPinterest(driver);
		smFacebook(driver);
		smInstagram(driver);
		smYoutube(driver);
		smTiktok(driver);
		smWhatsapp(driver);
		driver.switchTo().window(parentWindow);
	}


}
