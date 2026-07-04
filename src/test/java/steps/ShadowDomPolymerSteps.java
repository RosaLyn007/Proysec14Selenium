package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Assertions;
import utilities.Logs;

public class ShadowDomPolymerSteps {
    private static final Logger log = LogManager.getLogger(ShadowDomPolymerSteps.class);
    Pages.PageShadowDom PageShadow = new Pages.PageShadowDom(Hooks.driver);

    @Given("visitar en chrome una tienda online que tenga ShadowDOM {string}")
    public void visitarTiendaOnlineQueTengaShadowDOM(String url) {
        Logs.info("Abriendo la pagina web");
        Hooks.driver.get(url);
        System.out.printf(url);
        Assertions.assertTrue(url.contains("shop.polymer-project"),
                "La URL no es la correcta");
        try {
            Thread.sleep(3000); // solo para ver la página 👀
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }


    @When("Seleccionar la sección Ladies Outerwear")
    public void seleccionarLaSecciónLadiesOuterwear() {
        PageShadow.seleccionarProductosParaMujer();
        log.info("se abrieron las puertas para ingresar a la ropa de chicas!!!");
    }

    @Then("Validar que se listen los productos para mujer")
    public void validarQueSeListenProductosdeMujer() {
        PageShadow.validarQueSeListenLosProductosParaMujer();

    }
}

