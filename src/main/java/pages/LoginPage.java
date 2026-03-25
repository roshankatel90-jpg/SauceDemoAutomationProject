package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;
    private By userNameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");


    private By errorMessage = By.tagName("h3");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUserName(String userName){
        driver.findElement(userNameField).sendKeys(userName);
    }
    public void enterPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }
    public void clickLoginButton(){
        driver.findElement(loginButton).click();
    }
    public void actualErrorMessage(){
        driver.findElement(errorMessage).getText();
    }


}
