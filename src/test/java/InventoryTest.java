import basicsetup.Base;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTest extends Base {

    @BeforeMethod
    public void testValidLogin(){
        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("standard_user");
        logObject.enterPassword("secret_sauce");
        logObject.clickLoginButton();
        //Assertions
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl,"https://www.saucedemo.com/inventory.html");
    }

    @Test(priority = 1)
    public void priceLowHigh(){
        /* no need to write in each method as it is written above and run as before method.
         LoginPage logObject = new LoginPage(driver);
         logObject.enterUserName("standard_user");
         logObject.enterPassword("secret_sauce");
         logObject.clickLoginButton();*/

        InventoryPage invObject = new InventoryPage(driver);
        invObject.selectPriceLowToHigh(); //calling

        // Get actual prices from UI
        List<Double> actualPrices = invObject.getPrices();

        // Create expected sorted list
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        // Assertion
        Assert.assertEquals(actualPrices, expectedPrices, "Prices are NOT sorted Low to High");
    }

    @Test(priority = 2)
    public void priceHighLow(){

        InventoryPage invObject = new InventoryPage(driver);
        invObject.selectPriceHighToLow();

        // Get actual prices from UI
        List<Double> actualPrices = invObject.getPrices();

        // Create expected sorted list (descending)
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices, Collections.reverseOrder());

        // Assertion
        Assert.assertEquals(actualPrices, expectedPrices, "Prices are NOT sorted High to Low");
    }

    @Test(priority =3)
    public void nameAtoZ(){
        InventoryPage invObject = new InventoryPage(driver);
        invObject.selectAtoZ();

        List<String> actualNames = invObject.getProductNames();

        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames);

        Assert.assertEquals(actualNames, expectedNames, "Names are NOT sorted A to Z");
    }

    @Test(priority = 4)
    public void nameZtoA(){
        InventoryPage invObject = new InventoryPage(driver);
        invObject.selectZtoA();

        List<String> actualNames = invObject.getProductNames();

        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames, Collections.reverseOrder());

        Assert.assertEquals(actualNames, expectedNames, "Names are NOT sorted Z to A");
    }

    @Test(priority = 5)
    public void addToCart(){
        InventoryPage invObject = new InventoryPage(driver);
        invObject.addFirstItemsToCart(2);

        invObject.clickOnCartIcon();
    }
}
