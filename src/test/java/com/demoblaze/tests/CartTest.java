package com.demoblaze.tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

/**
 * Pruebas del carrito de compras en demoblaze.com
 */
public class CartTest extends BaseTest {

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Navega a la página de un producto por su nombre visible y hace clic.
     */
    private void clickProduct(String productName) {
        WebDriverWait wait = getWait();
        // Esperar a que los productos carguen
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("a.hrefch")));
        // Buscar el producto por su texto
        WebElement product = driver.findElement(By.linkText(productName));
        product.click();
    }

    /**
     * Hace clic en "Add to cart" y acepta la alerta.
     * Retorna el texto de la alerta para validación.
     */
    private String addToCartAndAcceptAlert() {
        WebDriverWait wait = getWait();
        // Esperar a que el botón "Add to cart" sea clickeable
        WebElement addBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a.btn.btn-success.btn-lg"))
        );
        addBtn.click();

        // Esperar la alerta del navegador
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();

        return alertText;
    }

    /**
     * Navega al carrito.
     */
    private void goToCart() {
        WebDriverWait wait = getWait();
        WebElement cartLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("cartur"))
        );
        cartLink.click();
        // Esperar a que la tabla del carrito cargue
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("tbodyid")));
    }

    /**
     * Navega a la página principal.
     */
    private void goToHome() {
        WebDriverWait wait = getWait();
        WebElement homeLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a.nav-link[href='index.html']"))
        );
        homeLink.click();
        // Esperar a que los productos carguen
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("a.hrefch")));
    }

    /**
     * Obtiene los nombres de los productos que están en el carrito.
     */
    private List<String> getCartProductNames() {
        // Pequeña espera para que la tabla cargue completamente
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

        List<WebElement> rows = driver.findElements(By.cssSelector("#tbodyid tr"));
        return rows.stream()
                .map(row -> row.findElement(By.cssSelector("td:nth-child(2)")).getText())
                .toList();
    }

    // =========================================================================
    // TC-CART-01: Agregar producto
    // =========================================================================
    @Test(description = "TC-CART-01: Agregar producto, validar alerta y presencia en carrito")
    public void testAddProduct() {
        String productName = "Samsung galaxy s6";

        // 1. Clic en el producto
        clickProduct(productName);

        // 2. Agregar al carrito y validar la alerta
        String alertText = addToCartAndAcceptAlert();
        Assert.assertTrue(alertText.contains("Product added"),
                "La alerta debe contener 'Product added'. Texto recibido: " + alertText);

        // 3. Ir al carrito
        goToCart();

        // 4. Validar que el producto está en el carrito
        List<String> cartProducts = getCartProductNames();
        Assert.assertTrue(
                cartProducts.stream().anyMatch(name -> name.equalsIgnoreCase(productName)),
                "El producto '" + productName + "' debe estar en el carrito. " +
                        "Productos encontrados: " + cartProducts
        );

        System.out.println("✓ TC-CART-01 PASÓ: Producto agregado y validado en carrito.");
    }

    // TC-CART-02: Agregar múltiples productos
    @Test(description = "TC-CART-02: Agregar 2 productos distintos y validar ambos en carrito")
    public void testAddMultipleProducts() {
        String product1 = "Samsung galaxy s6";
        String product2 = "Nokia lumia 1520";

        // 1. Agregar primer producto
        clickProduct(product1);
        addToCartAndAcceptAlert();

        // 2. Volver a Home
        goToHome();

        // 3. Agregar segundo producto
        clickProduct(product2);
        addToCartAndAcceptAlert();

        // 4. Ir al carrito
        goToCart();

        // 5. Validar que ambos productos están en el carrito
        List<String> cartProducts = getCartProductNames();

        Assert.assertTrue(
                cartProducts.stream().anyMatch(name -> name.equalsIgnoreCase(product1)),
                "El producto '" + product1 + "' debe estar en el carrito. " +
                        "Productos encontrados: " + cartProducts
        );
        Assert.assertTrue(
                cartProducts.stream().anyMatch(name -> name.equalsIgnoreCase(product2)),
                "El producto '" + product2 + "' debe estar en el carrito. " +
                        "Productos encontrados: " + cartProducts
        );

        System.out.println("✓ TC-CART-02 PASÓ: Ambos productos validados en carrito.");
    }

    // TC-CART-03: Eliminar producto
    @Test(description = "TC-CART-03: Eliminar producto y validar que desaparece del carrito")
    public void testDeleteProduct() {
        String productName = "Samsung galaxy s6";

        // 1. Agregar un producto
        clickProduct(productName);
        addToCartAndAcceptAlert();

        // 2. Ir al carrito
        goToCart();

        // 3. Validar que el producto está en el carrito
        List<String> cartBefore = getCartProductNames();
        Assert.assertTrue(
                cartBefore.stream().anyMatch(name -> name.equalsIgnoreCase(productName)),
                "El producto debe estar en el carrito antes de eliminar."
        );

        // 4. Hacer clic en "Delete"
        WebElement deleteLink = driver.findElement(By.linkText("Delete"));
        deleteLink.click();

        // 5. Esperar a que el producto desaparezca
        try { Thread.sleep(3000); } catch (InterruptedException ignored) {}

        // 6. Validar que el producto ya no está
        List<WebElement> remainingRows = driver.findElements(By.cssSelector("#tbodyid tr"));
        boolean productStillExists = remainingRows.stream()
                .anyMatch(row -> {
                    List<WebElement> cells = row.findElements(By.cssSelector("td:nth-child(2)"));
                    return !cells.isEmpty() && cells.get(0).getText().equalsIgnoreCase(productName);
                });

        Assert.assertFalse(productStillExists,
                "El producto '" + productName + "' NO debe estar en el carrito después de eliminarlo.");

        System.out.println("✓ TC-CART-03 PASÓ: Producto eliminado correctamente del carrito.");
    }

    // TC-CART-04: Persistencia del carrito
    @Test(description = "TC-CART-04: Agregar producto, refrescar y validar que persiste")
    public void testCartPersistence() {
        String productName = "Samsung galaxy s6";

        // 1. Agregar un producto
        clickProduct(productName);
        addToCartAndAcceptAlert();

        // 2. Ir al carrito
        goToCart();

        // 3. Validar que el producto está
        List<String> cartBefore = getCartProductNames();
        Assert.assertTrue(
                cartBefore.stream().anyMatch(name -> name.equalsIgnoreCase(productName)),
                "El producto debe estar en el carrito antes del refresh."
        );

        // 4. Refrescar la página
        driver.navigate().refresh();

        // 5. Esperar a que la tabla cargue después del refresh
        WebDriverWait wait = getWait();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("tbodyid")));
        try { Thread.sleep(3000); } catch (InterruptedException ignored) {}

        // 6. Validar que el producto sigue en el carrito
        List<String> cartAfter = getCartProductNames();
        Assert.assertTrue(
                cartAfter.stream().anyMatch(name -> name.equalsIgnoreCase(productName)),
                "El producto '" + productName + "' debe persistir después de refrescar la página. " +
                        "Productos encontrados: " + cartAfter
        );

        System.out.println("✓ TC-CART-04 PASÓ: Producto persiste en carrito tras refresh.");
    }
}
