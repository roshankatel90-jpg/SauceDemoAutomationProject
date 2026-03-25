import basicsetup.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class InventoryTest extends Base {


    @Test(priority = 1)
    public void priceLowHigh(){

        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("standard_user");
        logObject.enterPassword("secret_sauce");
        logObject.clickLoginButton();

        InventoryPage invObject = new InventoryPage(driver);
        invObject.selectPriceLowToHigh(); //calling

        //Assertions
    }

    @Test(priority = 2)
    public void priceHighLow(){
        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("standard_user");
        logObject.enterPassword("secret_sauce");
        logObject.clickLoginButton();

        InventoryPage invObject = new InventoryPage(driver);
        invObject.selectPriceHighToLow();
    }

    @Test(priority =3)
    public void nameAtoZ(){
        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("standard_user");
        logObject.enterPassword("secret_sauce");
        logObject.clickLoginButton();

        InventoryPage invObject = new InventoryPage(driver);
        invObject.selectAtoZ();
    }

    @Test(priority = 4)
    public void nameZtoA(){
        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("standard_user");
        logObject.enterPassword("secret_sauce");
        logObject.clickLoginButton();

        InventoryPage invObject = new InventoryPage(driver);
        invObject.selectZtoA();
    }

    @Test(priority = 5)
    public void addToCart(){
        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("standard_user");
        logObject.enterPassword("secret_sauce");
        logObject.clickLoginButton();

        InventoryPage invObject = new InventoryPage(driver);
        invObject.addRandomItemsToCart(2);

        invObject.clickOnCartIcon();

    }
}
