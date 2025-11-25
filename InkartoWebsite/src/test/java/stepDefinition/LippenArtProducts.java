package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

//import com.inkarto.pages.BlinderClips;
import com.inkarto.pages.HomePage;
import com.inkarto.pages.LippenArt;
//import com.inkarto.pages.URLsPage;

import hook.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LippenArtProducts {
	WebDriver driver;
	HomePage hmp;
	LippenArt la;

	@Given("the user open the Inkarto Website")
	public void user_is_on_to_the_inkarto_Page() {
		driver = Hooks.driver;
		if (driver == null) {
			throw new RuntimeException("Driver is not initialized. Check Hooks setup.");
		}
		hmp = new HomePage(driver);
		la=new LippenArt(driver);
	}

	@When("user click on search icon")
	public void user_click_on_search_icon() {
		hmp.clickOnsearch();
	}

	@When("user  enter the {string} in search text box")
	public void user_enter_the_in_search_text_box(String string) {
		hmp.sendDataToSearch();
	}

	@Then("user navigate to the {string} Page")
	public void user_navigate_to_the_page(String string) {
		Assert.assertTrue(hmp.isDisplayLippenArt());
	}

	@When("user scroll upto filters")
	public void user_scroll_upto_filters() {
		la.scrolToFilter();
	}

	@When("check the availability of stock")
	public void check_the_availability_of_stock() {
		la.checkAvailability();
	}

	@When("user set the price of product")
	public void user_set_the_price_of_product() {
		la.setPrice();
	}

	@Then("the user see the products of {string}")
	public void the_user_see_the_products_of(String productKeyword) {
		Assert.assertTrue(hmp.isDisplayLippenArt());
	}

	@Then("user retives the list of products based on conditions above")
	public void user_retives_the_list_of_products_based_on_conditions_above() {
		la.printLippenArtProduct();
	}	
}
