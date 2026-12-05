
package pe.edu.cibertec.t2web.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage extends BasePage {

    private final By BTN_CHECKOUT = By.id("checkout");

    private final By ITEMS_CARRITO =
            By.className("cart_item");

    private final By NOMBRE_ITEM =
            By.className("inventory_item_name");

    public List<String> nombresProductos() {

        System.out.println(
                "URL actual del carrito: " +
                        getDriver().getCurrentUrl()
        );

        try {

            new WebDriverWait(
                    getDriver(),
                    Duration.ofSeconds(30)
            ).until(driver ->
                    driver.findElements(ITEMS_CARRITO).size() >= 2
            );

        } catch (TimeoutException e) {

            throw new AssertionError(
                    "No se encontraron los dos productos. " +
                            "URL actual: " + getDriver().getCurrentUrl() +
                            " | Titulo: " + getDriver().getTitle(),
                    e
            );
        }

        List<String> nombres = getDriver()
                .findElements(ITEMS_CARRITO)
                .stream()
                .map(item -> item.findElement(NOMBRE_ITEM))
                .map(WebElement::getText)
                .toList();

        System.out.println(
                "Productos encontrados: " + nombres
        );

        return nombres;
    }

    public void irAlCheckout() {
        clicable(BTN_CHECKOUT).click();
    }
}
