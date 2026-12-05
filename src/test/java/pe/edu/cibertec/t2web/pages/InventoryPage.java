
package pe.edu.cibertec.t2web.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

public class InventoryPage extends BasePage {

    private final By BTN_CARRITO =
            By.className("shopping_cart_link");

    private final By BADGE_CARRITO =
            By.className("shopping_cart_badge");

    private WebDriverWait espera(int segundos) {
        return new WebDriverWait(
                getDriver(),
                Duration.ofSeconds(segundos)
        );
    }

    private void esperarInventario() {
        espera(20).until(
                ExpectedConditions.urlContains("inventory.html")
        );

        espera(20).until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("inventory_list")
                )
        );

        espera(20).until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript(
                                "return document.readyState"
                        ).equals("complete")
        );
    }

    public void agregarMochilaYLuz() {
        esperarInventario();

        agregarProducto(
                "sauce-labs-backpack",
                "Sauce Labs Backpack",
                1
        );

        agregarProducto(
                "sauce-labs-bike-light",
                "Sauce Labs Bike Light",
                2
        );
    }

    private boolean estaVisible(By localizador) {
        return getDriver()
                .findElements(localizador)
                .stream()
                .anyMatch(WebElement::isDisplayed);
    }

    private int cantidadActual() {
        if (!estaVisible(BADGE_CARRITO)) {
            return 0;
        }

        return Integer.parseInt(
                getDriver()
                        .findElement(BADGE_CARRITO)
                        .getText()
                        .trim()
        );
    }

    private void agregarProducto(
            String codigo,
            String nombre,
            int cantidadEsperada) {

        By agregar = By.id("add-to-cart-" + codigo);
        By quitar = By.id("remove-" + codigo);

        for (int intento = 1; intento <= 3; intento++) {

            System.out.println(
                    "Agregando " + nombre +
                            " - Intento " + intento
            );

            if (!estaVisible(quitar)) {

                WebElement boton = espera(15).until(
                        ExpectedConditions.elementToBeClickable(
                                agregar
                        )
                );

                if (intento < 3) {
                    boton.click();
                } else {
                    System.out.println(
                            "Aplicando clic alternativo"
                    );

                    ((JavascriptExecutor) getDriver())
                            .executeScript(
                                    "arguments[0].click();",
                                    boton
                            );
                }
            }

            try {
                espera(7).until(driver ->
                        estaVisible(quitar)
                                && cantidadActual() >= cantidadEsperada
                );

                System.out.println(
                        nombre + " agregado correctamente"
                );

                System.out.println(
                        "Cantidad del carrito: " +
                                cantidadActual()
                );

                return;

            } catch (TimeoutException e) {

                System.out.println(
                        "No se confirmó el producto: " +
                                nombre
                );

                System.out.println(
                        "Cantidad actual: " +
                                cantidadActual()
                );

                if (intento < 3) {
                    getDriver().navigate().refresh();
                    esperarInventario();
                }
            }
        }

        throw new AssertionError(
                "No fue posible agregar " + nombre +
                        ". URL: " + getDriver().getCurrentUrl() +
                        ". Cantidad del carrito: " +
                        cantidadActual()
        );
    }

    public int cantidadProductos() {
        espera(15).until(driver ->
                estaVisible(BADGE_CARRITO)
        );

        return cantidadActual();
    }

    public void abrirCarrito() {
        espera(15).until(
                ExpectedConditions.elementToBeClickable(
                        BTN_CARRITO
                )
        ).click();

        espera(20).until(
                ExpectedConditions.urlContains("cart.html")
        );

        System.out.println(
                "Carrito abierto: " +
                        getDriver().getCurrentUrl()
        );
    }
}
