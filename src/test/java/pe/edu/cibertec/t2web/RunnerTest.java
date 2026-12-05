package pe.edu.cibertec.t2web;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "pe.edu.cibertec.t2web.definitions",
        tags = "@CheckoutT2",
        plugin = {"pretty"}
)
public class RunnerTest {
}
