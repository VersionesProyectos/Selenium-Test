package com.epam.automation.tests;

import com.epam.automation.pages.LoginPage;
import com.epam.automation.pages.ProductPage;
import org.junit.jupiter.api.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

import java.util.List;
import java.util.stream.Collectors;

public class ProductTest extends BaseTest {

    private LoginPage loginPage;
    private ProductPage productPage;

    @BeforeMethod
    public void setUpPage() {

        loginPage = new LoginPage(driver);
        productPage =new ProductPage(driver);
    }

    @Test
    public void testAgregarProductoAlCarrito() {
        loginPage.login("standard_user", "secret_sauce");

        productPage.setAddBackpackButton();

        Assert.assertEquals(productPage.getCartItemCount(), 1, "❌ El carrito no tiene el producto agregado.");
        System.out.println("✅ Producto agregado correctamente al carrito.");
    }

    @Test
    public void testOrdenarProductosPorPrecio() {
        loginPage.login("standard_user", "secret_sauce");

        productPage.sortProductsBy("Price (low to high)");

        List<Double> prices = productPage.getAllProductPrice();
        Assert.assertTrue(prices.equals(prices.stream().sorted().collect(Collectors.toList())),
                "❌ Los productos no están ordenados por precio ascendente.");
        System.out.println("✅ Productos ordenados correctamente por precio.");
    }

    @Test
    public void testLogoutDesdeMenu() {
        loginPage.login("standard_user", "secret_sauce");

        productPage.openMenu();
        productPage.logout();

        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "❌ No se volvió a la página de login.");
        System.out.println("✅ Logout realizado correctamente.");
    }
}
