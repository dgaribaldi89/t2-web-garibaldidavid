package pe.edu.cibertec.t2web.pages;

import java.time.Duration;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage extends PageObject {
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    protected WebElement visible(By locator) {
        return new WebDriverWait(getDriver(), TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clicable(By locator) {
        return new WebDriverWait(getDriver(), TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }
}
