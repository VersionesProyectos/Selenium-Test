package com.epam.automation.tests;

import com.epam.automation.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    private HomePage homePage;

    @BeforeMethod
    public void setUpPage() {
        homePage = new HomePage(driver);
    }

    @Test(description = "Go to the “Overall Rating” section and verify that “Lamborghini” appears")
    public void testVisibleImage() {

        // 1️⃣ Ir a la sección Overall Rating
        homePage.clickOverallRatingCategory();

        // 2️⃣ Validar visibilidad de la imagen Lamborghini
        Assert.assertTrue(homePage.isLamborghiniImageVisible(),
                "La imagen del Lamborghini no se muestra");

        // 3️⃣ Hacer clic en la imagen
        homePage.clickLamborghiniImage();

        // 4️⃣ Validar navegación usando la URL
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("lamborghini-diablo"),
                "No se navegó a la página correcta del Lamborghini Diablo");
    }

    @Test(description = "Verify that Home page is loaded")
    public void testHomePageIsLoaded() {
        // Verificar que la página cargó
        Assert.assertTrue(homePage.isPageLoaded(), "La página Home no se cargó correctamente");
    }
}
