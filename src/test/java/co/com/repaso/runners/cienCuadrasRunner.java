package co.com.repaso.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features="src/test/resources/features/cienCuadras.feature",
        tags = "@ActualizarDatos",
        glue="co.com.repaso.stepDefinitions",
        monochrome = true)
public class cienCuadrasRunner {
}
