package step_definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Test_steps {


		@Given("User is on Home Page")
		public void user_is_on_home_page() {
		   System.out.println("====================user_is_on_home_page()==================");
 System.out.println("====================some updations are done==================");

		}
		
		@When("User Navigate to LogIn Page")
		public void user_navigate_to_log_in_page() {
			   System.out.println("====================user_navigate_to_log_in_page()==================");

		}
		
		@When("User enters UserName and Password")
		public void user_enters_user_name_and_password() {
			   System.out.println("====================user_enters_user_name_and_password()==================");

		}
		
		@Then("Message displayed Login Successfully")
		public void message_displayed_login_successfully() {
			   System.out.println("====================message_displayed_login_successfully()==================");

		}
		
		@When("User Logout from the Application")
		public void user_logout_from_the_application() {
			   System.out.println("====================user_logout_from_the_application()==================");

		}
		
		@Then("Message displayed Logout Successfully")
		public void message_displayed_logout_successfully() {
			   System.out.println("====================message_displayed_logout_successfully()==================");

		}
	


}
