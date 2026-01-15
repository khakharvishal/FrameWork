package stepdefinition;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Search {
	
	
	@Given("Visit website as guest user")
	public void visit_website_as_guest_user() {
	    System.out.println("Visit website as guest user");
	}

	@When("user select the mobile category")
	public void user_select_the_mobile_category() {
	   System.out.println("user select the mobile category");
	}

	@And("click on the search icon")
	public void click_on_the_search_icon() {
	    System.out.println("click on the search icon");
	}

	@Then("user should able to see the various mobiles")
	public void user_should_able_to_see_the_various_mobiles() {
	  System.out.println("user should able to see the various mobiles");
	}
	@When("user select the TV category")
	public void user_select_the_tv_category() {
	   System.out.println("TV ");
	}

	@Then("user should able to see the various TV")
	public void user_should_able_to_see_the_various_tv() {
		System.out.println("TV ");
	}
}