package com.epam.automation.pages;

import com.epam.automation.base.BasePage;
import com.epam.automation.utils.TestUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ProductPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement addBackpackButton;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "inventory_item")
    private List<WebElement> productList;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(className = "logout_sidebar_link")
    private WebElement logoutLink;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductsPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(pageTitle));
            return pageTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void setAddBackpackButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addBackpackButton)).click();
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public int getCartItemCount() {
        try {
            return Integer.parseInt(cartBadge.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    public void sortProductsBy(String visibleText) {
        TestUtils.selectByVisibleText(sortDropdown, visibleText);
    }

    public int getTotalNumberOfProducts() {
        return productList.size();
    }

    public List<String> getAllProductNames() {
        return TestUtils.getTextFromElements(productNames);
    }

    public List<Double> getAllProductPrice() {
        return TestUtils.getDoubleFromElements(productPrices);
    }

    public void openMenu(){
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public void addProductToCart(String productName) {
        // 🔍 Buscar el nombre del producto en la lista de nombres
        WebElement productElement = TestUtils.findElementByText(productNames, productName);

        // 🔘 Encontrar el botón relativo dentro del contenedor del producto
        WebElement addButton = productElement.findElement(
                By.xpath("../../..//button[contains(text(), 'Add to cart')]")
        );

        // ⏳ Esperar a que sea clickeable y hacer clic
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }


}
