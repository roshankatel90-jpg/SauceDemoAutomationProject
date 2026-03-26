import basicsetup.Base;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

import java.time.Duration;

public class CartTest extends Base {
    WebDriverWait wait;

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

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, "https://www.saucedemo.com/inventory.html");

        // going to cart page by clicking on cart icon
        invObject.clickOnCartIcon();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe("https://www.saucedemo.com/cart.html"));
        String currentUrl1 = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl1, "https://www.saucedemo.com/cart.html");

        // clicking on checkout button (CartPage)
        CartPage cartObject = new CartPage(driver);
        cartObject.clickOnCheckoutButton();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe("https://www.saucedemo.com/checkout-step-one.html"));
        String currentUrl2 = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl2, "https://www.saucedemo.com/checkout-step-one.html");

        // filling information for checkout
        cartObject.fillUpInformation("Roshan", "Kattel", "44600");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe("https://www.saucedemo.com/checkout-step-two.html"));
        String currentUrl3 = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl3, "https://www.saucedemo.com/checkout-step-two.html");

        //finishing the checkout by clicking finish button
        cartObject.clickOnFinish();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe("https://www.saucedemo.com/checkout-complete.html"));
        String currentUrl4 = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl4, "https://www.saucedemo.com/checkout-complete.html");
    }
}
