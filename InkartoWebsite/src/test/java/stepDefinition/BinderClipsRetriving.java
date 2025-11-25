package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.inkarto.pages.BlinderClips;
import com.inkarto.pages.HomePage;
//import com.inkarto.pages.URLsPage;

import hook.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BinderClipsRetriving {
	WebDriver driver;
	HomePage hmp;
	BlinderClips bc;

	@Given("user is on to the inkarto Page")
	public void user_is_on_to_the_inkarto_Page() {
		driver = Hooks.driver;
		if (driver == null) {
			throw new RuntimeException("Driver is not initialized. Check Hooks setup.");
		}
		hmp = new HomePage(driver);
		bc=new BlinderClips(driver);
	}

	@When("user click on search Icon")
	public void user_click_on_search_icon() {
		hmp.clickOnsearch();
	}

	@When("user search for {string}")
	public void user_search_for(String string) {
		hmp.SearchForData();
	}

	@Then("user redirect to page of product under {string}")
	public void user_redirect_to_page_of_product_under(String string) {
		Assert.assertTrue(hmp.isDisplayfiles());
	}

	@When("user scroll to Select Checkbox {string}")
	public void user_scroll_to_select_checkbox(String string) {
		bc.scrollTocheckBoxBinderClips();
	}

	@Then("user retrive the list of product BinderClips")
	public void user_retrive_the_list_of_product_binder_clips() {
		bc.printBinderClips();
	}

}
