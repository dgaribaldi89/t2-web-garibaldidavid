package pe.edu.cibertec.t2web.pages;

import org.openqa.selenium.By;

public class CheckoutCompletePage extends BasePage {
    private final By LBL_MENSAJE_FINAL = By.className("complete-header");

    public String obtenerMensajeFinal() {
        return visible(LBL_MENSAJE_FINAL).getText();
    }
}
