package com.epam.automation.pages;

import com.epam.automation.base.BasePage;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {


    @FindBy(id = "user-name")
    private WebElement userNameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMenssage;

    @FindBy(className = "title")
    private WebElement productsTitle;// aparece cuando el login es exitoso


    public LoginPage(WebDriver driver) {
        super(driver);
    }

//    private void enterUserName(String userName) {
//        wait.until(ExpectedConditions.elementToBeClickable(userNameField));
//        sendKeys(userNameField, userName);
//    }
//    private void enterPassword(String password) {
//        sendKeys(passwordField, password);
//    }
//    private void clickSignIn() {
//        click(loginButton);
//    }
//    public void login(String userName, String password) {
//        enterUserName(userName);
//        enterPassword(password);
//        clickSignIn();
//
//        if (isErrorMessageDisplayed()) {
//            System.out.println("⚠️ Error mostrado: " + getErrorMassagetext());
//        } else if (!isLoginSucessful()) {
//            throw new IllegalStateException("Login failed: No se pudo determinar el estado del login.");
//        }
//
//    }

    public void login(String userName, String password) {

        wait.until(ExpectedConditions.visibilityOf(userNameField)).clear();
        userNameField.sendKeys(userName);

        wait.until(ExpectedConditions.visibilityOf(passwordField)).clear();
        passwordField.sendKeys(password);

        loginButton.click();
    }

    // ✅ Validar que la página de login está cargada correctamente
    public boolean isLoginPageDisplayed() {
        try {
            return userNameField.isDisplayed() && passwordField.isDisplayed() && loginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    //login exitoso
    public boolean isLoginSucessful() {
        try {
            return productsTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Valida que se muestra un mensaje de error
    public boolean isErrorMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMenssage));
            return errorMenssage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    //Obtiene el error mensaje
    public String getErrorMassagetext() {
        try {
            return errorMenssage.getText();
        } catch (Exception e) {
            return "No error found";
        }
    }
}
