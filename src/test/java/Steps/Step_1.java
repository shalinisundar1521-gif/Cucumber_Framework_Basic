
package Steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import Pages.SignIn_Page;

public class Step_1 {

    private final WebDriver driver;
    private final SignIn_Page signIn;

    public Step_1() {
        this.driver = Hooks.driver;
        this.signIn = new SignIn_Page(driver);
    }

    @Given("User is on the Amazon Registration page")
    public void user_is_on_the_amazon_registration_page() {
//    	 signIn.openHome();
//
//signIn.goDirectToSignIn();


   	 signIn.waitForPageReady();
    	    signIn.closeAnyModalIfPresent();  // we will create this method below

   	    boolean visible = signIn.isHeaderVisible();

    	    Assert.assertTrue(
    	        "Amazon header is not visible - a popup may be blocking.",
    	        visible
    	    );
    	

        Assert.assertTrue(
            "Not on Amazon home page",
            signIn.getPageTitle().toLowerCase().contains("amazon")
        );
    }

    @When("User click on My Account")
    public void user_click_on_my_account() {
//        signIn.clickAccountAndLists();
    	signIn.navigateToSignInViaHeader();
    }

@When("User enter the username {string}")
public void user_enter_username(String value) {
//   
	 signIn.enterInVisibleField(value); 
}


//    @When("User enter the {string}")
//    public void user_enter(String value) {
//        signIn.enterInVisibleField(value);
//    }

    @When("User click on the Continue button")
    public void user_click_on_the_continue_button() {
        signIn.clickContinue();
    }


@When("User enter the password {string}")
public void user_enter_password(String value) {
//    signIn.enterPassword(value);
	 signIn.enterInVisibleField(value);
}

    @When("User click on Sign-In button")
    public void user_click_on_sign_in_button() {
        signIn.clickSignIn();
    }

    @Then("User should verify success message after Sign-In {string}")
    public void user_should_verify_success_message_after_sign_in(String expectedMsg) {
        String greeting = signIn.getGreetingText();

        if (!greeting.isEmpty()) {
            // Normalize (Amazon shows "Hello, Shalini")
            String normalizedGreeting = greeting.replace(",", "").trim().toLowerCase();
            String normalizedExpected = expectedMsg.replace(",", "").trim().toLowerCase();

            Assert.assertTrue(
                "Greeting mismatch.\nExpected to contain: " + expectedMsg + "\nActual: " + greeting,
                normalizedGreeting.contains(normalizedExpected.replace("hello ", "").trim())
                || normalizedGreeting.contains(normalizedExpected)
            );
            return;
        }

        String error = signIn.getErrorText();
        Assert.assertFalse("Neither greeting nor error text found after sign-in.", error.isEmpty());

        String normError = error.toLowerCase();
        String normExpected = expectedMsg.toLowerCase();

        Assert.assertTrue(
            "Error mismatch.\nExpected to contain: " + expectedMsg + "\nActual: " + error,
            normError.contains("invalid")
                || normError.contains("incorrect")
                || normError.contains(normExpected)
        );
    }

    // Optional: backward compatibility with your earlier draft methods

//    @When("User click on Sign-In")
//    public void user_click_on_sign_in() {
//        user_click_on_sign_in_button();
//    }
//
//    @When("User Sign-In {string}")
//    public void user_sign_in(String mobileOrEmail) {
//        signIn.enterMobileOrEmail(mobileOrEmail);
//        signIn.clickContinue();
//    }
}
