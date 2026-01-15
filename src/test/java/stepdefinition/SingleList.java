package stepdefinition;

import java.util.List;
import java.util.Map;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;

public class SingleList {
	@Given("User is on registration page")
	public void user_is_on_registration_page() {
	    System.out.println("Given Registration page");
	}
	@When("user enters single registration data")
	public void user_enters_single_registration_data(DataTable dataTable) {
	   List<Map<String,String>> list =dataTable.asMaps(String.class,String.class);
	   for(Map<String,String> e : list)
	   { 
		   System.out.println(e.get("username"));
		   System.out.println(e.get("password"));
	   }
	}
	@Then("user registration is successfull")
	public void user_registration_is_successfull() {
		System.out.println("Then Registration successfull");
	    
	}

}
