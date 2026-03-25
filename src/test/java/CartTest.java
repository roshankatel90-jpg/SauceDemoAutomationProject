import basicsetup.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CartTest extends Base {
    @Test(priority = 1)
    public void addToCart() {
        //logging into the inventory page (from LoginPage)
        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("standard_user");
        logObject.enterPassword("secret_sauce");
        logObject.clickLoginButton();

        // selecting cart items randomly in inventory page (from InventoryPage)
        InventoryPage invObject = new InventoryPage(driver);
        invObject.addRandomItemsToCart(2); // change numbers randomly
        // going to cart page by clicking on cart icon
        invObject.clickOnCartIcon();

        // clicking on checkout button (CartPage)
        CartPage cartObject = new CartPage(driver);
        cartObject.clickOnCheckoutButton();

        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, "https://www.saucedemo.com/checkout-step-one.html");

        // filling information for checkout
        cartObject.fillUpInformation("Roshan", "Kattel", "4400");
        String currentUrl2 = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl2, "https://www.saucedemo.com/checkout-step-two.html");


        //finishing the checkout by clicking finish button
        cartObject.clickOnFinish();
        String currentUrl3 = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl3, "https://www.saucedemo.com/checkout-complete.html");
    }
}



//    @Test(priority=2)
//    public void testCheckoutButton(){
//        CartPage cartObject = new CartPage(driver);
//        cartObject.clickOnCheckoutButton();
//    }

