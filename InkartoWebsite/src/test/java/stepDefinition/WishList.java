package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.inkarto.pages.HomePage;
import com.inkarto.pages.URLsPage;
import com.inkarto.pages.WishListItems;

import hook.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class WishList {
	WebDriver driver;
	HomePage hmp;
	URLsPage up;
	WishListItems wli;

	@Given("user on to the Inkarto website")
	public void user_is_on_to_the_inkarto() {
		driver = Hooks.driver;
		if (driver == null) {
			throw new RuntimeException("Driver is not initialized. Check Hooks setup.");
		}
		hmp = new HomePage(driver);
		up = new URLsPage(driver);
		wli=new WishListItems(driver);
	}

	@When("user scroll to specialDeals")
	public void user_scroll_to_special_deals() {
		hmp.scrolltoSpecialDeals();
	}

	@When("user clcik on the logo of wishlist")
	public void user_clcik_on_the_logo_of_wishlist() {
		hmp.addToWishlist(driver);
	}

	@When("user click on wishlist icon on top most right")
	public void user_click_on_wishlist_icon_on_top_most_right() {
		hmp.clickWishList();
	}

	@Then("page is redirected to wishlist")
	public void page_is_redirected_to_wishlist() {
		String pageTitle = Hooks.driver.getTitle();
	    Assert.assertTrue(pageTitle.contains("Wishlist"), 
	        "Page title doesn't indicate Wishlist. Title was: " + pageTitle);
	}

	@Then("user retivce the list added to Wish Lits")
	public void user_retivce_the_list_added_to_wish_lits() {
		wli.retiveWishList();
	}

}
