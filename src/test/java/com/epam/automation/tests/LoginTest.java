package com.epam.automation.tests;

import com.epam.automation.pages.HomePage;
import com.epam.automation.utils.TestUtils;
import com.epam.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeMethod
    public void setUpPage() {
        loginPage = new LoginPage(driver);
    }

   @Test(description = "Verify that it's not correct credential")
    public void randomEmailLoginTest() {
        //LoginPage login = new LoginPage(driver);
        String randomEmail = TestUtils.generateRandomEmail();
       loginPage.login(randomEmail, "anyPassword");

        // Verificar que el login falló (loginForm sigue visible)
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "El usuario debería seguir en la página de login con email aleatorio");

        System.out.println("Login con email aleatorio no ingresó, como se esperaba.");
    }

    @Test(description = "Verify that is the correct credential")
    public void validLoginTest() {
        loginPage.login("holatest47@gmail.com", "Test789@@");
        // Verificar login exitoso
        Assert.assertTrue(loginPage.isLoginSuccessful(), "El usuario debería haber iniciado sesión correctamente");

        System.out.println("Login realizado correctamente.");
    }

    @Test(description = "Verify that the user close the sesion")
    public void logoutTest() {

        // 1️ Loguear
        loginPage.login("holatest47@gmail.com", "Test789@@");
        Assert.assertTrue(loginPage.isLoggedIn(), "Usuario debería estar logueado");

        // 2 ️Logout
        loginPage.logout();

        // 3️ Verificar logout
        Assert.assertTrue(loginPage.isLoggedOut(), "Usuario debería haber cerrado sesión correctamente");
    }

}
