package pe.edu.cibertec.t2web.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private final By TXT_USUARIO = By.id("user-name");
    private final By TXT_PASSWORD = By.id("password");
    private final By BTN_LOGIN = By.id("login-button");

    public void ingresarCredenciales(String usuario, String clave) {
        visible(TXT_USUARIO).sendKeys(usuario);
        visible(TXT_PASSWORD).sendKeys(clave);
        clicable(BTN_LOGIN).click();
    }
}
