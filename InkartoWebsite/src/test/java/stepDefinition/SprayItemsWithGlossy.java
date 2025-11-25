package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.inkarto.pages.GlossyItems;
import com.inkarto.pages.HomePage;

import hook.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SprayItemsWithGlossy {
	WebDriver driver;
	HomePage hmp;
	GlossyItems gi;
	@Given("user landed on inkarto main page")
	public void user_landed_on_inkarto_main_page() {
		driver = Hooks.driver;
		if (driver == null) {
			throw new RuntimeException("Driver is not initialized. Check Hooks setup.");
		}
		hmp = new HomePage(driver);
		gi=new GlossyItems(driver);
		
	}

	@When("user hover mouse on the {string}")
	public void user_hover_mouse_on_the(String string) {
		hmp.hoverArtSuppplies();
	}

	@When("hover the mouse on {string}")
	public void hover_the_mouse_on(String string) {
		hmp.hoverPaintsSubMneu();
	}

	@When("user click on the {string} from dropdow list")
	public void user_click_on_the_from_dropdow_list(String string) {
		hmp.clickOnSpray();
	}

	@Then("user navigates to page of spray Products")
	public void user_navigates_to_page_of_spray_products() {
		Assert.assertTrue(hmp.displaySparyPaints());
	}

	@Then("user scroll to down to check sparys")
	public void user_scroll_to_down_to_check_sparys() {
		gi.scrollToLoadMore();
	}

	@Then("retives the list of spary conatins\"Glossy\"")
	public void retives_the_list_of_spary_conatins_glossy() {
		gi.printListGlossySpray();
	}

}
