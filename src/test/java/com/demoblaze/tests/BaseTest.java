package com.demoblaze.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Clase base para todas las pruebas.
 * Configura y cierra el navegador Chrome antes/después de cada test.
 */
public class BaseTest {

    protected WebDriver driver;
    protected static final String BASE_URL = "https://www.demoblaze.com";

    @BeforeMethod
    public void setUp() {
        // Configura ChromeDriver automáticamente
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        // Descomenta la siguiente línea para ejecutar sin interfaz gráfica:
        // options.addArguments("--headless");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.get(BASE_URL);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
