import basicsetup.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CartTest extends Base {
    @Test
    public void addToCart() {
        //logging into the inventory page (from LoginPage)
        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("standard_user");
        logObject.enterPassword("secret_sauce");
        logObject.clickLoginButton();

        // selecting cart items serially in inventory page (from InventoryPage)
        InventoryPage invObject = new InventoryPage(driver);
        invObject.addFirstItemsToCart(3); // select numbers from first one serially.

        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, "https://www.saucedemo.com/inventory.html");

        // going to cart page by clicking on cart icon
        invObject.clickOnCartIcon();
        String currentUrl1 = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl1, "https://www.saucedemo.com/cart.html");

        // clicking on checkout button (CartPage)
        CartPage cartObject = new CartPage(driver);
        cartObject.clickOnCheckoutButton();

        String currentUrl2 = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl2, "https://www.saucedemo.com/checkout-step-one.html");

        // filling information for checkout
        cartObject.fillUpInformation("Roshan", "Kattel", "44600");

        String currentUrl3 = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl3, "https://www.saucedemo.com/checkout-step-two.html");

        //finishing the checkout by clicking finish button
        cartObject.clickOnFinish();
        String currentUrl4 = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl4, "https://www.saucedemo.com/checkout-complete.html");
    }
}
