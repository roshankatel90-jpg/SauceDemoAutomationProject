package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }
    private By checkoutButton = By.id("checkout");
    private By firstNameField=By.id("first-name");
    private By lastNameField=By.id("last-name");
    private By zipCodeField=By.id("postal-code");

    private By clickOnContinueButton=By.id("continue");

    private By clickOnFinishButton=By.id("finish");


    public void clickOnCheckoutButton(){
        driver.findElement(checkoutButton).click();
    }
    public void fillUpInformation(String firstName , String lastName , String zipCode){
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(zipCodeField).sendKeys(zipCode);
        driver.findElement(clickOnContinueButton).click();
    }

    public void clickOnFinish(){
        driver.findElement(clickOnFinishButton).click();
    }
}
