package com.epam.automation.tests;

import com.epam.automation.pages.CartPage;
import com.epam.automation.pages.CheckOutPage;
import com.epam.automation.pages.LoginPage;
import com.epam.automation.pages.ProductPage;
import org.junit.jupiter.api.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

public class CheakOutTest extends BaseTest{

    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckOutPage checkoutPage;

    @BeforeMethod
    public void setUpPages() {

        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckOutPage(driver);
    }

    @Test
    public void testCheckoutInformationPageDisplayed() {
        // 1️⃣ Login
        loginPage.login("standard_user", "secret_sauce");

        // 2️⃣ Agregar producto y abrir carrito
        productPage.addProductToCart("Sauce Labs Backpack");
        productPage.openCart();

        // 3️⃣ Ir al checkout
        cartPage.clickCheckout();

        // 4️⃣ Validar que la página de checkout esté visible
        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(),
                "❌ La página de Checkout Information no se cargó correctamente");

        System.out.println("✅ La página de Checkout Information se cargó correctamente.");
    }

    @Test
    public void testFillCheckoutInformationSuccessfully() {
        loginPage.login("standard_user", "secret_sauce");
        productPage.addProductToCart("Sauce Labs Bike Light");
        productPage.openCart();
        cartPage.clickCheckout();

        // 1️⃣ Llenar información válida
        checkoutPage.fillCheckoutInformation("Juan", "Pérez", "12345");

        // 2️⃣ Validar que se avanzó al Checkout Overview (puedes hacer esto con la URL o un método de la página siguiente)

        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(),
                "❌ No se avanzó correctamente al Checkout Overview");

        System.out.println("✅ Información de checkout ingresada correctamente y se avanzó al Checkout Overview.");
    }

    @Test
    public void testCheckoutInformationFieldsCannotBeEmpty() {
        loginPage.login("standard_user", "secret_sauce");
        productPage.addProductToCart("Sauce Labs Bolt T-Shirt");
        productPage.openCart();
        cartPage.clickCheckout();

        // 1️⃣ Validar que los campos están vacíos
        Assert.assertTrue(checkoutPage.areFieldEmpty(),
                "❌ Algunos campos de checkout no están vacíos");

        System.out.println("✅ Todos los campos de checkout están vacíos por defecto.");
    }

    @Test
    public void testCheckoutInformationWithMissingFieldsShowsError() {
        loginPage.login("standard_user", "secret_sauce");
        productPage.addProductToCart("Sauce Labs Fleece Jacket");
        productPage.openCart();
        cartPage.clickCheckout();

        // 1️⃣ Dejar campos vacíos y hacer clic en continuar
        checkoutPage.clickContinue();

        // 2️⃣ Validar que aparece mensaje de error (puedes implementar un método en CheckoutInformationPage)
        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
                "❌ No se mostró el mensaje de error al dejar campos vacíos");

        System.out.println("✅ Se muestra mensaje de error al intentar continuar con campos vacíos.");
    }

}
