package pe.edu.cibertec.t2web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CheckoutStepOnePage extends BasePage {
    private final By TXT_FIRST_NAME = By.id("first-name");
    private final By TXT_LAST_NAME = By.id("last-name");
    private final By TXT_POSTAL_CODE = By.id("postal-code");
    private final By BTN_CONTINUE = By.id("continue");

    public void completarDatos(String nombre, String apellido, String codigoPostal) {
        ingresar(TXT_FIRST_NAME, nombre);
        ingresar(TXT_LAST_NAME, apellido);
        ingresar(TXT_POSTAL_CODE, codigoPostal);
    }

    public void continuar() {
        clicable(BTN_CONTINUE).click();
    }

    private void ingresar(By locator, String valor) {
        WebElement campo = visible(locator);
        campo.clear();
        campo.sendKeys(valor);
    }
}
