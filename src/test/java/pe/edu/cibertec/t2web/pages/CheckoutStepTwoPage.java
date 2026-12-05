package pe.edu.cibertec.t2web.pages;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CheckoutStepTwoPage extends BasePage {
    private final By ITEMS_RESUMEN = By.className("cart_item");
    private final By NOMBRE_PRODUCTO = By.className("inventory_item_name");
    private final By PRECIO_PRODUCTO = By.className("inventory_item_price");
    private final By LBL_SUBTOTAL = By.className("summary_subtotal_label");
    private final By LBL_IMPUESTOS = By.className("summary_tax_label");
    private final By LBL_TOTAL = By.className("summary_total_label");
    private final By BTN_FINISH = By.id("finish");

    public Map<String, BigDecimal> detalleProductos() {
        visible(ITEMS_RESUMEN);
        Map<String, BigDecimal> productos = new LinkedHashMap<>();
        for (WebElement item : getDriver().findElements(ITEMS_RESUMEN)) {
            String nombre = item.findElement(NOMBRE_PRODUCTO).getText();
            BigDecimal precio = parsearImporte(item.findElement(PRECIO_PRODUCTO).getText());
            productos.put(nombre, precio);
        }
        return productos;
    }

    public BigDecimal subtotal() {
        return parsearImporte(visible(LBL_SUBTOTAL).getText());
    }

    public BigDecimal impuestos() {
        return parsearImporte(visible(LBL_IMPUESTOS).getText());
    }

    public BigDecimal total() {
        return parsearImporte(visible(LBL_TOTAL).getText());
    }

    public void finalizarCompra() {
        clicable(BTN_FINISH).click();
    }

    private BigDecimal parsearImporte(String texto) {
        return new BigDecimal(texto.replaceAll("[^0-9.]", ""));
    }
}
