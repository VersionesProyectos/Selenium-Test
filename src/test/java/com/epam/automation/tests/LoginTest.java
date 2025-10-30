package com.epam.automation.tests;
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


    @Test
    public void testLoginExitoso() {
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(loginPage.isLoginSucessful(), "El usuario debería haber iniciado sesión correctamente");
        System.out.println("✅ Login exitoso con usuario válido.");
    }

    @Test
    public void testLoginConUsuarioInvalido() {
        loginPage.login("usuario_incorrecto", "secret_sauce");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "❌ No se mostró mensaje de error");
        System.out.println("✅ Se mostró mensaje de error para usuario inválido: " + loginPage.getErrorMassagetext());
    }

    @Test
    public void testLoginConPasswordInvalido() {
        loginPage.login("standard_user", "password_incorrecta");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "❌ No se mostró mensaje de error");
        System.out.println("✅ Se mostró mensaje de error para contraseña inválida: " + loginPage.getErrorMassagetext());
    }

    @Test
    public void testLoginCamposVacios() {
        loginPage.login("", "");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "❌ No se mostró mensaje de error para campos vacíos");
        System.out.println("✅ Se mostró mensaje de error al intentar login con campos vacíos: " + loginPage.getErrorMassagetext());
    }

}
