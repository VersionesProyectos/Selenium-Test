package com.epam.automation.tests;

import com.epam.automation.pages.CartPage;
import com.epam.automation.pages.CheckOutPage;
import com.epam.automation.pages.LoginPage;
import com.epam.automation.pages.ProductPage;
import org.junit.jupiter.api.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

import java.util.List;

public class CartTest extends BaseTest {


    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckOutPage checkOutPage;

    @BeforeMethod
    public void setUpPages() {
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        checkOutPage = new CheckOutPage(driver);
    }

    @Test
    public void testAgregarYEliminarProductoDelCarrito() {

        loginPage.login("standard_user", "secret_sauce");
        productPage.addProductToCart("Sauce Labs Backpack");
        productPage.openCart();

        List<String> productos = cartPage.getAllCartItemNames();
        Assert.assertTrue(productos.contains("Sauce Labs Backpack"),
                "❌ El producto 'Sauce Labs Backpack' no se encontró en el carrito");

        System.out.println("✅ Productos actuales en el carrito: " + productos);

        cartPage.removeItemByName("Sauce Labs Backpack");

        Assert.assertFalse(cartPage.getAllCartItemNames().contains("Sauce Labs Backpack"),
                "❌ El producto no fue eliminado correctamente del carrito");

        Assert.assertTrue(cartPage.isCartEmpty(), "❌ El carrito no está vacío después de eliminar el producto");

        System.out.println("✅ El carrito está vacío correctamente.");
    }

    @Test
    public void testNavegarDeCarritoAProductos() {

        loginPage.login("standard_user", "secret_sauce");
        productPage.addProductToCart("Sauce Labs Bike Light");
        productPage.openCart();

        cartPage.clickContinueShopping();

        Assert.assertTrue(productPage.isProductsPageDisplayed(),
                "❌ No se volvió correctamente a la página de productos");

        System.out.println("✅ Se volvió correctamente a la página de productos.");
    }

    @Test
    public void testIrAlCheckoutDesdeCarrito() {

        loginPage.login("standard_user", "secret_sauce");
        productPage.addProductToCart("Sauce Labs Bolt T-Shirt");
        productPage.openCart();

        cartPage.clickCheckout();

        Assert.assertTrue(checkOutPage.isCheckoutPageDisplayed(),
                "❌ No se cargó la página de checkout correctamente");

        System.out.println("✅ Se llegó correctamente a la página de checkout.");
    }

}
