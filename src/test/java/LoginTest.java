import basicsetup.Base;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends Base {

    @Test(priority = 1)
    public void testInValidLogin(){
        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("test_data");
        logObject.enterPassword("test");
        logObject.clickLoginButton();
        //Assertions for invalid Login with error message
        // String currentUrl = driver.getCurrentUrl();
        //  Assert.assertEquals(currentUrl,"https://www.saucedemo.com/","Epic sadface: Username and password do not match any user in this service");

        String actualErrorMessage = driver.findElement(By.tagName("h3")).getText();
        String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";

        Assert.assertEquals(actualErrorMessage,expectedErrorMessage, "Error in assertions");
    }
    @Test(priority = 2)
    public void testLockedOutUser(){
        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("locked_out_user");
        logObject.enterPassword("secret_sauce");
        logObject.clickLoginButton();

        String actualErrorMessage = driver.findElement(By.tagName("h3")).getText();
        String expectedErrorMessage2 = "Epic sadface: Sorry, this user has been locked out.";
        Assert.assertEquals(actualErrorMessage,expectedErrorMessage2, "Assertions Error message for locked user");
    }
    @Test(priority = 3)
    public void testValidLogin(){
        LoginPage logObject = new LoginPage(driver);
        logObject.enterUserName("standard_user");
        logObject.enterPassword("secret_sauce");
        logObject.clickLoginButton();

        //Assertions
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl,"https://www.saucedemo.com/inventory.html");
    }
}
