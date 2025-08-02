package stepDefinations;
import io.cucumber.java.en.*;

public class Test_LogIn_StepDefinations 
{
	
	@Given("User enter the url")
	public void user_enter_the_url() 
	{
	    System.out.println(">>Url entered");
	}

	@When("^User enter the valide username (.+)$")
	public void user_enter_the_valide_username(String UsernameText)
	{
	    System.out.println(">>valide user name provided as - "+ UsernameText);
	}

	@And("^User enter the valide password (.+)$")
	public void user_enter_the_valide_password(String passwordText)
	{
	    System.out.println(">>Valide password is provided as - "+ passwordText);
	}

	@And("click on login button.")
	public void click_on_login_button() 
	{
	  System.out.println(">>Login Button clicked");
	}

	@Then("User should able to login successfully.")
	public void user_should_able_to_login_successfully() 
	{
	    System.out.println(">>user login successfully");
	}

	@When("User enter the invalide username {string}.")
	public void user_enter_the_invalide_username(String invalideUsernameText) 
	{
	   System.out.println(">>Invalide user name entered as - " +invalideUsernameText);
	}

	@When("User enter the invalide password {string}.")
	public void user_enter_the_invalide_password(String invalidepasswordText)
	{
	    System.out.println(">>Invalide password is provided as - "+ invalidepasswordText);
	}

	@Then("User should get proper warning massage.")
	public void user_should_get_proper_warning_massage() 
	{
	   System.out.println(">>Proper massage getting");
	}

	@When("User do not enter any username.")
	public void user_do_not_enter_any_username()
	{
		System.out.println(">>Username is not entered");
		
	}

	@When("User do not enter any password.")
	public void user_do_not_enter_any_password() 
	{
		System.out.println(">>password is not entered");
	}
}
