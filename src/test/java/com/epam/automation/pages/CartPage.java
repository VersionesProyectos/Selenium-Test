package com.epam.automation.pages;

import com.epam.automation.base.BasePage;
import com.epam.automation.utils.TestUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {

    @FindBy(className = "inventory_item_name")
    private List<WebElement> cartItemNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> cartItemPrices;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    //obtiene todos los nombres de los productos en el carrito
    public List<String> getAllCartItemNames() {
        return cartItemNames.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    //revizar
    public List<Double> getAllCartItemPrices() {
        return TestUtils.getDoubleFromElements(cartItemPrices);
    }

    public void clickCheckout() {
        click(checkoutButton);
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
    }


    // 🗑 Eliminar un producto por su nombre usando solo WebElement
    public void removeItemByName(String productName) {
        WebElement itemToRemove = null;

        // Buscar el producto
        for (WebElement item : cartItemNames) {
            if (item.getText().equalsIgnoreCase(productName)) {
                itemToRemove = item;
                break;
            }
        }

        if (itemToRemove == null) {
            throw new RuntimeException("Producto no encontrado en el carrito: " + productName);
        }

        // Buscar el botón "Remove" relativo al producto
        WebElement removeButton = null;
        List<WebElement> buttons = itemToRemove.findElements(By.xpath("../..//button"));
        for (WebElement btn : buttons) {
            if (btn.getText().equalsIgnoreCase("Remove")) {
                removeButton = btn;
                break;
            }
        }

        if (removeButton == null) {
            throw new RuntimeException("Botón 'Remove' no encontrado para el producto: " + productName);
        }

        removeButton.click();
    }

    //validar si el carrito esta vacio
    public boolean isCartEmpty() {
        return cartItemNames.isEmpty();
    }

}
