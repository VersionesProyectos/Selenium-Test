package com.epam.automation.utils;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;

public class TestUtils {

    // ===== Captura de pantalla =====
    public static String takeScreenshot(WebDriver driver, String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = testName + "_" + timestamp + ".png";
        String filePath = "screenshots/" + fileName;

        try {
            File screenshotDir = new File("screenshots");
            if (!screenshotDir.exists()) screenshotDir.mkdirs();

            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            FileUtils.copyFile(srcFile, destFile);

            System.out.println("Screenshot saved: " + filePath);
            return filePath;
        } catch (IOException e) {
            System.err.println("Error saving screenshot: " + e.getMessage());
            return null;
        }
    }



    // ===== Generador de emails aleatorios =====
    public static String generateRandomEmail() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        return "test_" + timestamp + "@example.com";
    }

    // ===== Pausa opcional =====
    public static void sleep(int milliseconds) {
        try { Thread.sleep(milliseconds); }
        catch (InterruptedException e) { e.printStackTrace(); }
    }

    // ===== Timestamp para logs o nombres de archivos =====
    public static String getCurrentTimestamp() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    // ===== Limpieza de strings =====
    public static String cleanString(String input) {
        if (input == null) return "";
        return input.trim().replaceAll("\\s+", " ");
    }

    // ===== Extraer solo números de un string =====
    public static String extractNumbers(String input) {
        if (input == null) return "";
        return input.replaceAll("[^0-9]", "");
    }
}
