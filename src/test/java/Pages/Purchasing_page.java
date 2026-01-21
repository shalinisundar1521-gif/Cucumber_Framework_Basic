package Pages;





import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Purchasing_page extends BasePage {

    private By cartIcon = By.id("nav-cart");  // Amazon Cart Icon
    private By proceedToBuyBtn = By.name("proceedToRetailCheckout"); // Proceed to Buy
    private By paymentUPIOption = By.xpath("//span[contains(text(),'UPI')]/parent::label");
    private By useThisUPIBtn = By.xpath("//input[@value='Select for UPI']");
    private By payWithUPIBtn = By.id("ppw-widgetEvent:InitPaymentButton");
    private By orderSuccessMessage = By.cssSelector("h1, h2"); // Titles on final page

    private By cartProductTitle = By.cssSelector("span.a-truncate-full"); // product title in cart

    public Purchasing_page(WebDriver driver) {
        super(driver);
    }

    public void clickCart() {
        click(cartIcon);
    }

    public String getCartProductName() {
        return getText(cartProductTitle);
    }

    public void clickProceedToBuy() {
        click(proceedToBuyBtn);
    }

    public void selectUPIPayment() {
        click(paymentUPIOption);
    }

    public void clickUseThisUPI() {
        click(useThisUPIBtn);
    }

    public void clickPayWithUPI() {
        click(payWithUPIBtn);
    }

    public String getSuccessMessage() {
        return getText(orderSuccessMessage);
    }
}



