package steps;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.Logs;

import java.time.Duration;

public class TutorialsPointScenariosSteps {
    private static final Logger log = LogManager.getLogger(TutorialsPointScenariosSteps.class);
    Pages.PageTutorialPoint pageTutorials = new Pages.PageTutorialPoint(Hooks.driver);

    @Given("visitar en chrome la pagina web tutorialspoint {string}")
    public void visitarLaPaginaWebTutorialspoint(String url) {

        Logs.info("Abriendo la pagina web: " + url);
        Hooks.driver.get(url);
        System.out.printf(url);
        // Espera explícita: espera dinámicamente a que la URL cargada contenga el parámetro que enviaste
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        boolean urlCorrecta = wait.until(ExpectedConditions.urlContains(url));

        // Aserción dinámica sobre la variable 'url'
        Assertions.assertTrue(urlCorrecta,
                "La URL no es la correcta. Esperada: " + url + " | Actual en navegador: " + Hooks.driver.getCurrentUrl());
    }

    @When("Seleccionar  {string}")
    public void seleccionar(String textoBoton) {
        pageTutorials.seleccionarNuevaPestana(textoBoton);
    }

    @Then("Validar que se genere una nueva pestaña en el navegador")
    public void validarNuevaPestanaEnElNavegador() {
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


    @When("subir un archivo a la pagina")
    public void subirUnArchivoALaPagina() {
        pageTutorials.subirArchivoRutaRelativa();

    }

    @Then("el sistema muestra el nombre del archivo")
    public void elSistemaMuestraElNombreDelArchivo() {
        pageTutorials.validarNombreArchivoEnPantalla();
    }


    @When("Seleccionar fechas y horas validas en los date Picker {string} y {string}")
    public void seleccionarFechasYHoras(String fechaUno, String fechaDos) {
        pageTutorials.seleccionarDataPicker(fechaUno, fechaDos);
        // En JUnit 5: assertEquals(expected, actual, message)
        Assertions.assertEquals(
                fechaUno,
                pageTutorials.ObtenerValorFechaUno(),
                "El primer DatePicker no coincide con la fecha ingresada"
        );

        Assertions.assertEquals(
                fechaDos,
                pageTutorials.ObtenerValorFechaDos(),
                "El segundo DatePicker no coincide con la fecha ingresada"
        );

    }
}
