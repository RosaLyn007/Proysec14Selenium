package steps;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Assertions;
import utilities.Logs;

public class TutorialsPointScenariosSteps {
    private static final Logger log = LogManager.getLogger(TutorialsPointScenariosSteps.class);
    Pages.PageTutorialPoint pageTutorials = new Pages.PageTutorialPoint(Hooks.driver);

    @Given("visitar en chrome la pagina web tutorialspoint {string}")
    public void visitarLaPaginaWebTutorialspoint(String url) {
        Logs.info("Abriendo la pagina web");
        Hooks.driver.get(url);
        System.out.printf(url);
        Assertions.assertTrue(url.contains("tutorialspoint.com/selenium/practice/browser-windows.php"),
                "La URL no es la correcta");
        try {
            Thread.sleep(3000); // solo para ver la página 👀
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @When("Seleccionar  {string}")
    public void seleccionar(String textoBoton) {
        pageTutorials.seleccionarNuevaPestana(textoBoton);
    }

    @Then("Validar que se genere una nueva pestaña en el navegador")
    public void validarNuevaPestañaEnElNavegador() {
        pageTutorials.nuevaPestanaVentana();
    }

    @And("Regresar a la pagina original")
    public void regresarALaPaginaOriginal() {
        pageTutorials.regresarAVentanaOriginal();
        log.info("finalizado el Scenario");
    }

    @When("Seleccionar boton  {string}")
    public void seleccionarBoton(String botonVentana) {
        pageTutorials.seleccionarNuevaVentana(botonVentana);
    }

    @Then("Validar que se genere una nueva ventana en el navegador")
    public void validarQueSeGenereUnaNuevaVentanaEnElNavegador() {
        pageTutorials.nuevaPestanaVentana();
    }

    @When("Seleccionar menu Nested Frames")
    public void seleccionarMenuNestedFrames() {
        pageTutorials.opcionNestedFrames();
    }

    @Then("Validar el label {string}")
    public void validarElLabel(String labelframe) {
        pageTutorials.validacionframe(labelframe);
    }


    @And("subir un archivo a la pagina")
    public void subirUnArchivoALaPagina() {
        pageTutorials.subirArchivoRutaRelativa();

    }

    @Then("el sistema muestra el nombre del archivo")
    public void elSistemaMuestraElNombreDelArchivo() {
        pageTutorials.validarNombreArchivoEnPantalla();
    }

    @When("Ir a la url {string}")
    public void irALaUrl(String url) { // practica de ir a la url directo sin seleccionar elementos

        Logs.info("Abriendo la pagina web");
        Hooks.driver.get(url);
        System.out.printf(url);
        Assertions.assertTrue(url.contains("practice/upload-download.php"),
                "La URL no es la correcta");
        try {
            Thread.sleep(3000); // solo para ver la página 👀
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
