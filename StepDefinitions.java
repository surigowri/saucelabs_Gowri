package io.github.gowri.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class StepDefinitions {

    WebDriver driver;
    PageClass pc;

    public StepDefinitions() {
        driver = new ChromeDriver();
        pc = new PageClass(driver);
    
    }
		@Given("I navigate to the Swag Labs login page")
		public void i_navigate_to_the_swag_labs_login_page() {

		  pc.loginPage();  
		}

		@When("I enter username {string}")
		public void i_enter_username(String string) {
			pc.enter_UserName();
		    
		}
		@When("I enter password {string}")
		public void i_enter_password(String string) {
		    pc.enter_Password();
		}
		@When("I click the login button")
		public void i_click_the_login_button() {
		   pc.click_LoginButton();
		}
		@Then("I should be logged in successfully")
		public void i_should_be_logged_in_successfully() {
		    pc.homePage();
		}
		@When("I add {string} to the cart")
		public void i_add_to_the_cart(String string) {
		   pc.click_AddToCart_Btn();
		}
		@When("I click the shopping cart icon")
		public void i_click_the_shopping_cart_icon() {
		   pc.click_AddToCart_Icon();
		}
		@When("I click the checkout button")
		public void i_click_the_checkout_button() {
		   pc.click_CheckOut_Btn();
		}
		@When("I enter customer details:")
		public void i_enter_customer_details(io.cucumber.datatable.DataTable dataTable) {
		    pc.enter_CustomerDetails();
		}
		@When("I click the continue button")
		public void i_click_the_continue_button() {
		   pc.click_Continue_Btn();
		}
		@When("I click the finish button")
		public void i_click_the_finish_button() {
		   pc.click_Finish_Btn();
		}
		@Then("I should see the order confirmation page")
		public void i_should_see_the_order_confirmation_page() {
		    pc.vrfy_CheckOut();
		}
		@Then("the confirmation message should be displayed")
		public void the_confirmation_message_should_be_displayed() {
		   pc.vrfy_ConfirmationPage();
		}
		
		@Given("I navigate to the login page")
		public void i_navigate_to_the_login_page() {
			pc.loginPage();  

		}

		@When("I attempt to login with username {string} and password {string}")
		public void i_attempt_to_login_with_username_and_password(String string, String string2) {
			pc.invalid_Credentials();
		}

		@Then("I should see an authentication error message")
		public void i_should_see_an_authentication_error_message() {
		   pc.vrfy_ErrorMessage();
		   
		}

		@Then("I should remain on the login page")
		public void i_should_remain_on_the_login_page() {
			pc.loginPage(); 
		}

		
		
		
		
}