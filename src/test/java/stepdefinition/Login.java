package stepdefinition;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
	import io.cucumber.java.en.Given;
	import io.cucumber.java.en.Then;
	import io.cucumber.java.en.When;

	public class Login 
	{
		static WebDriver driver;
		@Given("User navigate to login page")
		public void user_navigate_to_login_page() 
		{
		    System.out.println("User Navigate to login page");
//			driver = new ChromeDriver();
//			driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
//			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}

		@When("^User enter valid email address (.+)$")
		public void user_enter_valid_email_address(String userName) 
		{
		    System.out.println("User enter the "+ userName );
			//driver.findElement(By.id("input-email")).sendKeys(userName);
		}

		@And("^User enter valid password (.+)$")
		public void user_enter_valid_password(String pword) 
		{
			System.out.println("User enter the "+ pword );
			//driver.findElement(By.id("input-password")).sendKeys(password);
		}

		@And("Click on login button")
		public void click_on_login_button() 
		{
		    System.out.println("Click on Login Button");
			//driver.findElement(By.xpath("//input[@value='Login']")).click();
			
		}

		@Then("User should login successfully")
		public void user_should_login_successfully() 
		{
		   System.out.println("User is successfully login");
		   //System.out.println("User login Successfully");
		}
		
		
	}
