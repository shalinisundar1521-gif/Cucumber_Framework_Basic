package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Search_page extends BasePage {

	 private By searchBox = By.id("twotabsearchtextbox");
	    private By searchButton = By.id("nav-search-submit-button");

	    private By productList = By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']");
	    private By addToCartBtn = By.xpath("//div[@data-cy='title-recipe']//a");

	    private By accountAndLists = By.id("nav-link-accountList");
	    private By signOutButton = By.xpath("//span[text()='Sign Out']");

	    private By signOutSuccessMessage = By.cssSelector("h1");

	    public Search_page(WebDriver driver) {
	        super(driver);
	    }

	    public void searchProduct(String productName) {
	        type(searchBox, productName);
	        click(searchButton);
	    }



	    public void clickFirstProduct() {
	        List<WebElement> products = driver.findElements(productList);
	        if (products.size() > 0) {
	            products.get(0).click();
	        } else {
	            throw new RuntimeException("No products found");
	        }
	    }

	    public void addToCart() {

     click(addToCartBtn);

    // Correct product link locator
    By productLink = By.xpath("//span[@id='submit.add-to-cart']");

    // Wait & click the first product link
  
    click(productLink);

//    // Switch to product page and click Add to Cart
//    By addToCartBtn = By.id("add-to-cart-button");
//    waitForClickable(addToCartBtn).click();
}

//	        click(addToCartButton);
	    

	    public void openAccountDropdown() {
	        click(accountAndLists);
	    }

	    public void signOut() {
	        click(signOutButton);
	    }

	    public String getSignOutMessage() {
	        return getText(signOutSuccessMessage);
	    }
	}



