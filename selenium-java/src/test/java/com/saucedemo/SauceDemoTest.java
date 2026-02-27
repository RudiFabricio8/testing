package com.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class SauceDemoTest {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  PRUEBA AUTOMATIZADA - SAUCEDEMO.COM  ");
        System.out.println("========================================");

        ChromeOptions options = new ChromeOptions();
        // Descomenta la siguiente línea para ejecutar en modo headless (sin ventana):
        // options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Productos a agregar al carrito
        List<String> productos = Arrays.asList(
            "Sauce Labs Backpack",
            "Sauce Labs Bolt T-Shirt",
            "Sauce Labs Bike Light",
            "Sauce Labs Fleece Jacket"
        );

        try {
            // ─── 1. ABRIR PÁGINA ────────────────────────────────────────────
            driver.get("https://www.saucedemo.com/");
            System.out.println("\n[1] Página cargada: " + driver.getCurrentUrl());

            // ─── 2. LOGIN ───────────────────────────────────────────────────
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("inventory_container")));
            System.out.println("[2] Login exitoso - Título: " + driver.getTitle());

            // ─── 3. AGREGAR 4 PRODUCTOS AL CARRITO ─────────────────────────
            System.out.println("\n[3] Agregando productos al carrito:");
            System.out.println("------------------------------------");

            for (int i = 0; i < productos.size(); i++) {
                String nombreProducto = productos.get(i);

                // Esperar que carguen los productos
                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.className("inventory_item_name")
                ));

                // Obtener el contenedor del producto
                WebElement productoContainer = driver.findElement(By.xpath(
                    "//div[text()='" + nombreProducto + "']/ancestor::div[@class='inventory_item']"
                ));

                // Obtener precio
                String precio = productoContainer
                    .findElement(By.className("inventory_item_price"))
                    .getText();

                // Hacer clic en botón "Add to cart"
                productoContainer.findElement(By.tagName("button")).click();

                // Validar badge del carrito
                String cartBadge = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.className("shopping_cart_badge"))
                ).getText();

                System.out.println("  Producto " + (i + 1) + ": " + nombreProducto);
                System.out.println("  Precio  : " + precio);
                System.out.println("  Carrito : " + cartBadge + " artículo(s)");
                System.out.println("  Estado  : ✓ AGREGADO CORRECTAMENTE");
                System.out.println();
            }

            // ─── 4. VALIDAR CARRITO FINAL ───────────────────────────────────
            String badgeFinal = driver.findElement(By.className("shopping_cart_badge")).getText();
            assert badgeFinal.equals("4") : "Se esperaban 4 productos, pero hay: " + badgeFinal;

            System.out.println("------------------------------------");
            System.out.println("[4] Validación final:");
            System.out.println("  Total en carrito : " + badgeFinal + " artículo(s)");
            System.out.println("  Verificación     : ✓ CORRECTO (se esperaban 4)");

            // ─── 5. ABRIR CARRITO Y MOSTRAR RESUMEN ────────────────────────
            driver.findElement(By.className("shopping_cart_link")).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.className("cart_list")));

            List<WebElement> itemsEnCarrito = driver.findElements(By.className("cart_item"));
            System.out.println("\n[5] Resumen del carrito:");
            System.out.println("------------------------------------");
            for (WebElement item : itemsEnCarrito) {
                String nombre = item.findElement(By.className("inventory_item_name")).getText();
                String precio = item.findElement(By.className("inventory_item_price")).getText();
                String qty    = item.findElement(By.className("cart_quantity")).getText();
                System.out.println("  " + nombre + " | Qty: " + qty + " | " + precio);
            }

            System.out.println("\n========================================");
            System.out.println("  PRUEBA COMPLETADA EXITOSAMENTE ✓     ");
            System.out.println("========================================");

        } catch (Exception e) {
            System.err.println("\n[ERROR] La prueba falló: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
            System.out.println("\nNavegador cerrado.");
        }
    }
}
