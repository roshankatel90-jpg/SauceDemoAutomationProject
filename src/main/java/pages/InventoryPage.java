package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    private By shortDropdown = By.className("product_sort_container");
    private By addToCartButton = By.xpath("//button[text()='Add to cart']");
    private By clickOnCart= By.id("shopping_cart_container");

    private By priceTag = By.className("inventory_item_price");
    private By productNames = By.className("inventory_item_name");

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
    /* int return type for returning value how many you want to add items starting from first one simultaneously
       to the cart and passing count for values that we are going to send*/
    public int addFirstItemsToCart(int count){
        List<WebElement> buttons = driver.findElements(addToCartButton);

        for (int i=0; i<count; i++){
            buttons.get(i).click();
        }
        return count;
    }
    public void clickOnCartIcon(){
        driver.findElement(clickOnCart).click();
    }
        /*    public void listOfPrices() {
       List<WebElement> prices = driver.findElements(By.className("inventory_item_price"));
        for (WebElement price : prices) {
           System.out.println(price.getText());
        }
         }*/


    //for sorting prices
        /*List<Double> defines the return type, Double.parseDouble() converts text → number, return prices; sends back the list*/
    public List<Double> getPrices() {
        List<WebElement> priceElements = driver.findElements(priceTag);
        List<Double> prices = new ArrayList<>();

        for (WebElement element : priceElements) {
            String text = element.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(text));
        }
        return prices;
    }

    // for sorting names
    public List<String> getProductNames() {
        List<WebElement> elements = driver.findElements(productNames);
        List<String> names = new ArrayList<>();

        for (WebElement el : elements) {
            names.add(el.getText().trim());
        }
        return names;
    }

}
