package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.Collections;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    private By shortDropdown = By.className("product_sort_container");
    private By addToCartButton = By.xpath("//button[text()='Add to cart']");
    private By clickOnCart= By.id("shopping_cart_container");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectPriceLowToHigh() {
        WebElement dropdownElement = driver.findElement(shortDropdown);
        Select drpElement = new Select(dropdownElement);
        drpElement.selectByValue("lohi");
    }
    public void selectPriceHighToLow(){
        WebElement dropdownElement = driver.findElement(shortDropdown);
        Select drpElement = new Select(dropdownElement);
        drpElement.selectByValue("hilo");
    }
    public void selectAtoZ(){
        WebElement dropdownElement = driver.findElement(shortDropdown);
        Select drpElement = new Select(dropdownElement);
        drpElement.selectByValue("az");
    }
    public void selectZtoA(){
        WebElement dropdownElement = driver.findElement(shortDropdown);
        Select drpElement = new Select(dropdownElement);
        drpElement.selectByValue("za");
    }
    // int return type for returning value how many you want to add items to the cart and passing count for values that we are going to send
    public int addRandomItemsToCart(int count){

        List<WebElement> buttons = driver.findElements(addToCartButton);

        for (int i=0; i<count; i++){
            buttons.get(i).click();
        }
        return count;
    }
    public void clickOnCartIcon(){
        driver.findElement(clickOnCart).click();
    }

}
