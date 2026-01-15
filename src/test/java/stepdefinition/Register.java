package stepdefinition;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Register 
{
	@Given("user navigate to register page")
	public void user_navigate_to_register_page() {
	    System.out.println("Navigate to login page");
	}

	@When("^user enter first name .*$")
	public void user_enter_first_name() {
		System.out.println("First Name");
	}

	@And("^user enter Last Name .*$")
	public void user_enter_last_name() {
		System.out.println("last_name");
	}

	@And("^user enter E-Mail .*$")
	public void user_enter_e_mail() {
		System.out.println("e_mail");
	}

	@And("^user enter Telephone [0-9]*$")
	public void user_enter_telephone() {
		System.out.println("telephone");
	}

	@And("^user enter Password .*$")
	public void user_enter_password() {
		System.out.println("password");
	}

	@And("user enter Password Confirm ")
	public void user_enter_password_confirm() {
		System.out.println("password_confirm");
	}

	@And("user select No from newsletter")
	public void user_select_no_from_newsletter() {
		System.out.println("newsletter");
	}

	@And("click on Privacy policy checkbox")
	public void click_on_privacy_policy_checkbox() {
		System.out.println("policy_checkbox");
	}

	@And("click on continue")
	public void click_on_continue() {
		System.out.println("click_on_continue");
	}

	@Then("user should able to see the “Your Account Has Been Created!” message")
	public void user_should_able_to_see_the_your_account_has_been_created_message() {
		System.out.println("account_has_been_created_message");
	}
}
