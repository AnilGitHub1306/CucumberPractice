package stepDefinations;

import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;



public class Test_Register_StepDefinations 
{
	
	@Given("^User navagate to the register account page$")
	public void user_navagate_to_the_register_account_page() 
	{
	    System.out.println(">>User navigated to the register account page");
	}

	@When("User enter firstname {string} in firstname text field")
	public void user_enter_firstname_in_firstname_text_field(String userFirstname) 
	{
	    System.out.println(">>Usr enter first name field as - "+userFirstname );
	}

	@When("User enter lastname {string} in lastname text field")
	public void user_enter_lastname_in_lastname_text_field(String userLastname) 
	{
		  System.out.println(">>Usr enter last name field as - "+userLastname );
	}

	@When("User enter emailaddress {string} in emailaddress text field")
	public void user_enter_emailaddress_in_emailaddress_text_field(String usersEmailAddress) 
	{
		System.out.println(">>User enter emailid in email field as - "+usersEmailAddress );
	}

	@When("User enter telephone {string} in telephone text field")
	public void user_enter_telephone_in_telephone_text_field(String telephone) 
	{
		System.out.println(">>User enter telephone in telephone field as - "+telephone );
	}

	@When("User enter password {string} in password text field")
	public void user_enter_password_in_password_text_field(String password) 
	{
		System.out.println(">>User enter password in password field as - "+password );
	}

	@When("User enter password {string} in password confirm text field")
	public void user_enter_password_in_password_confirm_text_field(String confirmedPassword) 
	{
		System.out.println(">>User enter password in confirmed password field as - "+confirmedPassword );
	}

	@When("^user select privacy police field$")
	public void user_select_privacy_police_field() 
	{
	   System.out.println(">>User cliked privacy policy filed");
	}

	@When("^User click on continue button$")
	public void user_click_on_continue_button() 
	{
	    System.out.println(">>User clicked continue button");
	}

	@Then("Account gets successfully created$")
	public void account_gets_successfully_created() 
	{
	    System.out.println(">>Account successfully created");
	}

	@When("^Select yes for newsletter$")
	public void select_yes_for_newsletter() 
	{
	    System.out.println(">>Selected yes for newsletter");
	}

	@When("^user do not enter any details to any field$")
	public void user_do_not_enter_any_details_to_any_field() 
	{
	   System.out.println(">>user has not enter any details to any field");
	}

	@When("^Clicks on continue button$")
	public void clicks_on_continue_button() 
	{
	   System.out.println(">>User clicked on continue button");
	}

	@Then("^Warning massages should be displayed for manditory field$")
	public void warning_massages_should_be_displayed_for_manditory_field() 
	{
	   System.out.println(">>Warning massages should be displayed for manditory field");
	}

	@Then("^Warning massage about the duplicate email address should be displayed$")
	public void warning_massage_about_the_duplicate_email_address_should_be_displayed() 
	{
	   System.out.println(">>Warning massage about the duplicate email address should be displayed");
	}

	@Given("user enter the below details")
	public void user_enter_the_below_details(DataTable table)
	{
		 Map<String,String> map =table.asMap(String.class, String.class);
		 
		 System.out.println("user enter the firstname: "+map.get("firstname"));
		 System.out.println("user enter the lastname: "+map.get("lastname"));
		 System.out.println("user enter the emailaddress: "+map.get("emailaddress"));
		 System.out.println("user enter the telephone: "+map.get("telephone"));
		 System.out.println("user enter the password: "+map.get("password"));
		 System.out.println("user enter the confirmed password: "+map.get("password"));
	}
}
