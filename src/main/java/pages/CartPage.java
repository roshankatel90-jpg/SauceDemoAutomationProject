package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By checkoutButton = By.id("checkout");
    private By firstNameField=By.id("first-name");
    private By lastNameField=By.id("last-name");
    private By zipCodeField=By.id("postal-code");
    private By clickOnContinueButton=By.id("continue");
    private By clickOnFinishButton=By.id("finish");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    }
    private WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
        private WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        }

    public void clickOnCheckoutButton(){
        waitForClickable(checkoutButton).click();

    }
    public void fillUpInformation(String firstName , String lastName , String zipCode){
        waitForVisibility(firstNameField).sendKeys(firstName);
        waitForVisibility(lastNameField).sendKeys(lastName);
        waitForVisibility(zipCodeField).sendKeys(zipCode);
        waitForClickable(clickOnContinueButton).click();

    }

    public void clickOnFinish(){
       waitForClickable(clickOnFinishButton).click();
        //wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnFinishButton)).click();
    }
}
