package com.epam.automation.pages;

import com.epam.automation.base.BasePage;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {


    @FindBy(css = "div.a-alert-content")
    private WebElement errorMessageBox;

    @FindBy(xpath ="//input[@name='login']")
    private WebElement emailInput;

    @FindBy(xpath="//input[@name='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//form//button[@type='submit']")
    private WebElement signInSubmit;


    @FindBy(xpath = "//span[starts-with(text(),'Hi,')]")
    private WebElement userGreeting;

    @FindBy(xpath = "//button[text()='Login']") // boton login visible antes de loguear
    private WebElement loginButton;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutButton;



    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(emailInput));
        sendKeys(emailInput, email);
    }

//    public void clickContinue() {
//        click(submitContinue);
//    }

    public void enterPassword(String password) {
        sendKeys(passwordInput, password);
    }

    public void clickSignIn() {
        click(signInSubmit);
    }

    public void login(String email, String password) {
        enterEmail(email);
        //clickContinue();
        enterPassword(password);
        clickSignIn();

        if (isErrorMessageDisplayed()) {
            throw new IllegalStateException("Login failed: " + getErrorMessage());
        }
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessageBox);
    }

    public String getErrorMessage() {
        return isErrorMessageDisplayed() ? getText(errorMessageBox) : "";
    }

    public boolean isLoginPageDisplayed() {
        try {
            // Opción 1: Revisar un elemento único de la página
            return isDisplayed(emailInput);
        } catch (Exception e) {
            return false;
        }
    }


    // Método para verificar login exitoso
    public boolean isLoginSuccessful() {
        try {
            return userGreeting.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void logout() {
        logoutButton.click();
    }


    public boolean isLoggedIn() {
        try {
            return userGreeting.isDisplayed() && logoutButton.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isLoggedOut() {
        try {
            return loginButton.isDisplayed() && !logoutButton.isDisplayed();
        } catch (NoSuchElementException e) {
            return true; // logoutButton no existe → ya salió
        }
    }
}
