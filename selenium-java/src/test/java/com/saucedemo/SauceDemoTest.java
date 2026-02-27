package com.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SauceDemoTest {
    public static void main(String[] args) {
        // Inicializar el driver y maximizar ventana
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        // Crear objeto WebDriverWait (equivalente a wait en tu python)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Login exitoso
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // Esperar contenedor de inventario y validar título (como en tu assert de
            // Python)
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("inventory_container")));
            if (!driver.getTitle().contains("Swag Labs")) {
                throw new RuntimeException("El título de la página no coincide.");
            }

            // Esperar a que los elementos del producto se desplieguen
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.className("inventory_item_name")));

            // Obtener todos los contenedores de los productos
            List<WebElement> productContainers = driver.findElements(By.className("inventory_item"));

            System.out.println("==========================================");

            // Ciclo para agregar los primeros 4 artículos al carrito
            for (int i = 0; i < 4 && i < productContainers.size(); i++) {
                WebElement container = productContainers.get(i);

                // Obtener nombre y precio
                String name = container.findElement(By.className("inventory_item_name")).getText();
                String price = container.findElement(By.className("inventory_item_price")).getText();
                System.out.println("Agregando: " + name + " | Precio: " + price);

                // Agregar al carrito (click en el botón dentro del contenedor)
                container.findElement(By.tagName("button")).click();
            }

            // Validar carrito
            WebElement cartBadge = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.className("shopping_cart_badge")));

            // Validamos que diga "4" en vez de "1"
            if (!cartBadge.getText().equals("4")) {
                throw new RuntimeException("Error: El carrito no tiene 4 artículos.");
            }

            System.out.println("==========================================");
            System.out.println("RESULTADO FINAL: 4 Productos agregados correctamente");
            System.out.println("==========================================");

            // Breve pausa para que puedas tomar captura antes de que se cierre
            Thread.sleep(3000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // Cerrar el navegador
            driver.quit();
        }
    }
}
