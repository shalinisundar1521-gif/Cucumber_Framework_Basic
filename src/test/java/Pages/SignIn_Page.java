
package Pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignIn_Page extends BasePage {

	 private By accountAndLists = By.id("nav-link-accountList");
	    private By headerSignInButtonInDropdown = By.cssSelector("#nav-flyout-ya-signin a.nav-action-button");

	    // Primary locators on sign-in page
	    private By emailAp = By.id("ap_email");              // most common
	    private By emailAlt = By.cssSelector("input[name='email']"); // fallback
	    private By continueBtn = By.id("continue");
	    private By passwordInput = By.id("ap_password");
	    private By signInBtn = By.id("signInSubmit");

	    // Greeting and error
	    private By helloGreeting = By.id("nav-link-accountList-nav-line-1");
	    private By errorListItem = By.cssSelector("#auth-error-message-box .a-list-item");
	    private By alertContent  = By.cssSelector("div.a-alert-content");

	    // Overlays that may block
	    private By cookieAccept = By.id("sp-cc-accept");
	    private By closeButton = By.cssSelector("button[aria-label='Close']");

	    public SignIn_Page(WebDriver driver) {
	        super(driver);
	    }

	    // ---------- Utilities ----------

public void waitForPageReady() {
        new WebDriverWait(driver, Duration.ofSeconds(20))
            .until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));
    }


	    public void closeAnyModalIfPresent() {
	        try { if (isVisible(cookieAccept)) click(cookieAccept); } catch (Exception ignored) {}
	        try { if (isVisible(closeButton)) click(closeButton); } catch (Exception ignored) {}
	    }

	    public boolean isHeaderVisible() {
	        try { return isVisible(accountAndLists); } catch (Exception e) { return false; }
	    }

	    // ---------- Robust navigation to Sign-In form ----------
	    public void openHome() {
	        driver.get("https://www.amazon.in/");
	        waitForPageReady();
	        closeAnyModalIfPresent();
	        if (!isHeaderVisible()) {
	            // try once more (slow connections/anim overlays)
	            closeAnyModalIfPresent();
	        }
	    }

	    /**
	     * This is the most reliable way: go straight to Sign-In URL and wait for email field.
	     * Use if your test requires deterministic entry.
	     */
	    public void goDirectToSignIn() {
	        driver.get("https://www.amazon.in/ap/signin");
	        waitForPageReady();
	        closeAnyModalIfPresent();
	        waitForEmailFieldAnyVariant();
	    }

	    /**
	     * Alternate flow (via header): Click "Account & Lists" and then the Sign-in button in dropdown.
	     * Amazon sometimes requires hover; clicking usually opens the sign-in page directly.
	     */
	    public void navigateToSignInViaHeader() {
	        click(accountAndLists);
	        // Some builds show sign-in in dropdown; others take you directly.
	        // If dropdown appears with button, click it.
	        try {
	            if (isVisible(headerSignInButtonInDropdown)) {
	                click(headerSignInButtonInDropdown);
	            }
	        } catch (Exception ignored) { }
	        waitForPageReady();
	        closeAnyModalIfPresent();
	        waitForEmailFieldAnyVariant();
	    }

	    /**
	     * Wait for any acceptable email field variant to be visible.
	     */
	    public WebElement waitForEmailFieldAnyVariant() {
	        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        try {
	            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(emailAp));
	        } catch (TimeoutException e) {
	            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(emailAlt));
	        }
	    }

	    // ---------- Actions on sign-in form ----------
	    public void enterMobileOrEmail(String value) {
	        WebElement email = waitForEmailFieldAnyVariant();
	        email.clear();
	        email.sendKeys(value);
	    }

	    public void clickContinue() {
	        click(continueBtn);
	    }

	    public void enterPassword(String pwd) {
	        WebElement el = waitForClickable(passwordInput);
	        el.clear();
	        el.sendKeys(pwd);
	    }

	    public void clickSignIn() {
	        click(signInBtn);
	    }

	    /**
	     * Flexible helper for "User enter {string}" step:
	     * - If email field is present, type there, else type in password field.
	     */
	    public void enterInVisibleField(String value) {
	        if (isVisible(emailAp) || isVisible(emailAlt)) {
	            enterMobileOrEmail(value);
	        } else {
	            enterPassword(value);
	        }
	    }

	    public String getGreetingText() {
	        try { return getText(helloGreeting); } catch (Exception e) { return ""; }
	    }

	    public String getErrorText() {
	        try { if (isVisible(errorListItem)) return getText(errorListItem); } catch (Exception ignored) {}
	        try { if (isVisible(alertContent))  return getText(alertContent);  } catch (Exception ignored) {}
	        return "";
	    }

	    public boolean isSignedIn() {
	        return !getGreetingText().isEmpty();
	    }
}


//private By headerAccount = By.id("nav-link-accountList");
//
//public boolean isHeaderVisible() {
//    try {
//        return isVisible(headerAccount);
//    } catch (Exception e) {
//        return false;
//    }
//}
//
//private By cookieAccept = By.id("sp-cc-accept");
//private By closeButton = By.cssSelector("button[aria-label='Close']");
//
//public void closeAnyModalIfPresent() {
//    try { if (isVisible(cookieAccept)) click(cookieAccept); } catch (Exception ignored) {}
//    try { if (isVisible(closeButton)) click(closeButton); } catch (Exception ignored) {}
//}
//
//
//    private By accountAndLists = By.id("nav-link-accountList");
//    private By mobileOrEmail = By.id("ap_email");
//    private By continueBtn = By.id("continue");
//    private By passwordInput = By.id("ap_password");
//    private By signInBtn = By.id("signInSubmit");
//
//    // Greeting after login (e.g., "Hello, Shalini")
//    private By helloGreeting = By.id("nav-link-accountList-nav-line-1");
//
//    // Error blocks (Amazon can vary)
//    private By errorListItem = By.cssSelector("#auth-error-message-box .a-list-item");
//    private By alertContent  = By.cssSelector("div.a-alert-content");
//
//    public SignIn_Page(WebDriver driver) {
//        super(driver);
//    }
//
//    public void clickAccountAndLists() {
//        click(accountAndLists);
//    }
//
//    public void enterMobileOrEmail(String value) {
//        type(mobileOrEmail, value);
//    }
//
//    public void clickContinue() {
//        click(continueBtn);
//    }
//
//    public void enterPassword(String pwd) {
//        type(passwordInput, pwd);
//    }
//
//    public void clickSignIn() {
//        click(signInBtn);
//    }
//
//    /**
//     * Flexible helper for ambiguous step: "User enter {string}".
//     * Types into visible field (email/phone first, else password).
//     */
//    public void enterInVisibleField(String value) {
//        if (isVisible(mobileOrEmail)) {
//            enterMobileOrEmail(value);
//        } else {
//            enterPassword(value);
//        }
//    }
//
//    public String getGreetingText() {
//        try {
//            return getText(helloGreeting);
//        } catch (Exception e) {
//            return "";
//        }
//    }
//
//    public String getErrorText() {
//        try {
//            if (isVisible(errorListItem)) {
//                return getText(errorListItem);
//            }
//        } catch (Exception ignored) { }
//        try {
//            if (isVisible(alertContent)) {
//                return getText(alertContent);
//            }
//        } catch (Exception ignored) { }
//        return "";
//    }
//
//    public boolean isSignedIn() {
//        return !getGreetingText().isEmpty();
//    }
//
//public void waitForPageReady() {
//    new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
//        .until(d -> ((org.openqa.selenium.JavascriptExecutor) d)
//            .executeScript("return document.readyState").equals("complete"));
//}



