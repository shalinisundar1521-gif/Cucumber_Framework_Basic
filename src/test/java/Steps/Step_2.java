package Steps;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import Pages.Search_page;
import Pages.SignIn_Page;
import io.cucumber.java.en.Given;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step_2{
private final WebDriver driver;
private final SignIn_Page signIn;
private final Search_page searchpage;

public Step_2() {
    this.driver = Hooks.driver;
    this.signIn = new SignIn_Page(driver);
    this.searchpage = new Search_page(driver);
}


@Then("User is search the product {string}")
public void user_is_search_the_product(String productName) {
    
	searchpage.searchProduct(productName);
}

@Then("User is click on the product")
public void user_is_click_on_the_product() {
	searchpage.clickFirstProduct();  
	
}

@Then("User should add product to Add to cart")
public void user_should_add_product_to_add_to_cart() {
	searchpage.addToCart();
}

@Then("User click on Account & Lists drop down")
public void user_click_on_account_lists_drop_down() {
	searchpage.openAccountDropdown();
	
}

@Then("User select Sign Out")
public void user_select_sign_out() {
    
	searchpage.signOut();
}

@Then("User should verify the Sign Out Success message {string}")
public void user_should_verify_the_sign_out_success_message(String expectedMessage) {
    

String actualMessage = searchpage.getSignOutMessage();
        Assert.assertTrue("Expected message not visible!", actualMessage.contains(expectedMessage));

}
}



	
