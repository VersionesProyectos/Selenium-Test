package com.epam.automation.pages;

import com.epam.automation.base.BasePage;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[img[@src='/img/overall.jpg']]")
    private WebElement overallRatingCategory;

    //@FindBy(xpath = "//img[@title=\"Lamborghini Diablo\"]")
    @FindBy(xpath = "/html/body/my-app/div/main/my-overall/div/div/table/tbody/tr[1]/td[1]/a/img")
    private WebElement pictureLamborghiniDevil;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Hacer clic en la categoría Overall Rating
    public void clickOverallRatingCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(overallRatingCategory));
        overallRatingCategory.click();
    }


    // Espera a que la imagen sea visible
    public void waitForLamborghiniImage() {
        wait.until(ExpectedConditions.visibilityOf(pictureLamborghiniDevil));
    }

    // Verifica si la imagen está visible
    public boolean isLamborghiniImageVisible() {
        try {
            waitForLamborghiniImage();
            return pictureLamborghiniDevil.isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    // Hacer clic en la imagen
    public void clickLamborghiniImage() {
        waitForLamborghiniImage(); // Asegura que la imagen esté lista para clic
        pictureLamborghiniDevil.click();
    }


        // Espera a que un elemento clave esté visible
        public boolean isPageLoaded() {
            try {
                wait.until(ExpectedConditions.visibilityOf(overallRatingCategory));
                return overallRatingCategory.isDisplayed();
            } catch (TimeoutException | NoSuchElementException e) {
                return false;
            }
        }
}





