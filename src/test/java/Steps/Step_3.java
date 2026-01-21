package Steps;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import Pages.Purchasing_page;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step_3 {

private final WebDriver driver;
    private final Purchasing_page purchasingpage;

    public Step_3() {
        this.driver = Hooks.driver;
        this.purchasingpage = new Purchasing_page(driver);
    }

	
	@Then("User click on cart")
	public void user_click_on_cart() {
	   
		purchasingpage.clickCart();
	}

	@Then("User view the product details")
	public void user_view_the_product_details() {
	    

String productName = purchasingpage.getCartProductName();
        System.out.println("Product in Cart: " + productName);
        Assert.assertFalse("Product name is missing in cart!", productName.isEmpty());

	}

	@Then("User click on Proceed to Buy")
	public void user_click_on_proceed_to_buy() {
		purchasingpage.clickProceedToBuy();
	}

	@Then("User select the Payment method")
	public void user_select_the_payment_method() {
	    
		purchasingpage.selectUPIPayment();
	}

	@Then("User click on use this UPI")
	public void user_click_on_use_this_upi() {
	    
		purchasingpage.clickUseThisUPI();
	}

	@Then("User click on Pay with UPI")
	public void user_click_on_pay_with_upi() {
		purchasingpage.clickPayWithUPI();
	    
	}

	@Then("User should verify the purchase product success message {string}")
	public void user_should_verify_the_purchase_product_success_message(String expectedMessage) {
	    

String actualMsg = purchasingpage.getSuccessMessage();
        Assert.assertTrue(
            "Expected success message not found! Actual: " + actualMsg,
            actualMsg.contains(expectedMessage)
        );
    }

	}





