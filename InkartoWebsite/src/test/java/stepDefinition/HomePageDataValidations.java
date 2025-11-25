package stepDefinition;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.inkarto.pages.HomePage;
import com.inkarto.pages.URLsPage;

import hook.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageDataValidations {
	  WebDriver driver;
	    HomePage hmp;
	    URLsPage up;
	@Given("user is on to the inkarto")
	public void user_is_on_to_the_inkarto() {
		driver = Hooks.driver;
        if (driver == null) {
            throw new RuntimeException("Driver is not initialized. Check Hooks setup.");
        }
        hmp = new HomePage(driver);
        up=new URLsPage(driver);
	}

	@When("user see Followers  of website on top")
	public void user_see_followers_of_website_on_top() {
		Assert.assertTrue(hmp.display());
	}

	@Then("Retrive the number of followers")
	public void retrive_the_number_of_followers() {
		hmp.getFollowers();
	}

	@When("user hover mouse on to stationary")
	public void user_hover_mouse_on_to_stationary() {
		hmp.mousehover();
	}

	@When("user hover the mouse to subMenu stickyNotes")
	public void user_hover_the_mouse_to_sub_menu_sticky_notes() {
		hmp.subMenuHover();
	}

	@Then("user retrive the list of notes")
	public void user_retrive_the_list_of_notes() {
		hmp.printList();
	}

	@When("user hover mouse on to Craft Materail")
	public void user_hover_mouse_on_to_craft_materail() {
		hmp.craftMOuseHOver();
	}

	@When("user goes to submenu hover mouse to paper")
	public void user_goes_to_submenu_hover_mouse_to_paper() {
		hmp.craftSubMneu();
	}

	@Then("user check weather QullingPaper dispaly or not")
	public void user_check_weather_qulling_paper_dispaly_or_not() throws IOException {
		hmp.qulliPaperPresent();
	}

	@When("user scroll down to footer connectt with us")
	public void user_scroll_down_to_footer_connectt_with_us() {
		hmp.scrollToConnect();
	}

	@Then("retrive the data of connect with us")
	public void retrive_the_data_of_connect_with_us() {
		hmp.printDetails();
	}

	@When("user scroll down to SupportInkarto")
	public void user_scroll_down_to_support_inkarto() {
		up.scrollForSM(driver);
	}

	@Then("retrive the Hyperlinks of the website")
	public void retrive_the_hyperlinks_of_the_website() throws IOException {
		up.gettingAllSocialMediaURLs(driver);
	}

	@When("user scroll down to letsGet in touch")
	public void user_scroll_down_to_lets_get_in_touch() {
		hmp.scrollToLetsGetInTouch();
	}

	@When("user give wroong credential")
	public void user_give_wroong_credential() {
		hmp.enterEmail();
	}

	@When("click on the subscribe")
	public void click_on_the_subscribe() {
		hmp.clickSubscribe();
	}

	@Then("user will get the erros message")
	public void user_will_get_the_erros_message() throws IOException {
		hmp.errorMessageSbuscribe();
	}

}
