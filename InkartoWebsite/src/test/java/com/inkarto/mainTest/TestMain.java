package com.inkarto.mainTest;

import org.openqa.selenium.WebDriver;

import com.inkarto.pages.BlinderClips;
import com.inkarto.pages.GlossyItems;
import com.inkarto.pages.HomePage;
import com.inkarto.pages.LippenArt;
import com.inkarto.pages.RegisAndLogin;
import com.inkarto.pages.URLsPage;
import com.inkarto.pages.WishListItems;
import com.inkarto.utilities.DriverSetup;

public class TestMain {
	
	public static void main(String[] args) {
		DriverSetup obj=new DriverSetup();
		WebDriver driver= obj.driverInstantiate("chrome");
		HomePage hp=new HomePage(driver);
		URLsPage up=new URLsPage(driver);
		RegisAndLogin rl=new RegisAndLogin(driver);
		//Register and login validation
		System.out.println("------------------------CASE-1--------------------------");
		rl.loginValidation(driver);
		
		//Getting StickyNotes subMenu
		System.out.println("------------------------CASE-2--------------------------");
		//hp.getStickyNotesMenu(driver);
		//Checking presence of Qiling paper in craft-> papers
		System.out.println("------------------------CASE-3--------------------------");
		//hp.getQilingPaperExistence(driver);
		//Getting followers list
		System.out.println("------------------------CASE-4--------------------------");
		hp.getFollowers();
		//Lets get in touch email validation
		System.out.println("------------------------CASE-5--------------------------");
		//hp.emailValidation(driver);
		//connect with us details
		System.out.println("------------------------CASE-6--------------------------");
		//hp.connectWithUs(driver);
		
		
		
		//Fetching all socail media urls
		System.out.println("------------------------CASE-7--------------------------");
		//up.gettingAllSocialMediaURLs(driver);
		
		//Getting Binder clips items
		BlinderClips bc=new BlinderClips(driver);
		System.out.println("------------------------CASE-8--------------------------");
		//bc.printingBinderClips();
		
		//Getting Gloosy items
		GlossyItems gi=new GlossyItems(driver);
		System.out.println("------------------------CASE-9--------------------------");
		//gi.printingGlossyItems(driver);
		
		//Getting Lippen art items
		LippenArt la=new LippenArt(driver);
		System.out.println("------------------------CASE-10--------------------------");
		//la.printingLippanArts();
		
		
		WishListItems wl=new WishListItems(driver);
		//Printing wishlist
		System.out.println("------------------------CASE-11--------------------------");
		wl.printingWishList(driver);
		obj.driverTearDown();
	}

}
