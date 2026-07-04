package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import utilities.Logs;

public class SaucedemoUrlSteps {
   /* @Given("")  se crea vacio para que el feature lo reconozca
    public void prueba(){} */

    private String currentUrl;
    private String firstUrl;
    private String secondUrl;

    @Given("visitar en chrome la pagina web")
    public void visitarLaPaginaWeb() {
        Logs.info("Abriendo la pagina web");
        Hooks.driver.get("https://www.saucedemo.com");

        try {
            Thread.sleep(3000); // solo para ver la página 👀
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @When("Obtengo la url")
    public void obtengoLaUrl() {
        currentUrl = Hooks.driver.getCurrentUrl();
        Logs.info("URL obtenida: %s", currentUrl);

    }

    @Then("verifico que la url a ingresar sea {string}")
    public void verificoUrl(String url) {
        Assertions.assertEquals(
                url,
                currentUrl,
                "La URL no es la esperada"
        );

    }

    @Given("visitar en chrome las paginas web")
    public void visitarEnChromeLasPaginasWeb() {
        Logs.info("Abriendo la pagina web 1");
        Hooks.driver.get("https://the-internet.herokuapp.com/");
        firstUrl = Hooks.driver.getCurrentUrl();
        Logs.info("Abriendo la pagina web 2");
        Hooks.driver.get("https://github.com");
        secondUrl = Hooks.driver.getCurrentUrl();
        Hooks.driver.navigate().back();

        try {
            Thread.sleep(2000); // solo para ver la página 👀
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @When("Obtengo las urls")
    public void obtengoLasUrls() {
        Logs.info("URLs obtenidas");

    }

    @Then("verifico que las urls a ingresar sean {string} y {string}")
    public void verificoQueLasUrlsAIngresarSeanY(String url1, String url2) {
        Assertions.assertEquals(
                url1,
                firstUrl,
                "La primera URL no es la esperada"
        );

        Assertions.assertEquals(
                url2,
                secondUrl,
                "La segunda URL no es la esperada"
        );
    }


}
