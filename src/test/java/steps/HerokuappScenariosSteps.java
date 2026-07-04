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

import java.util.List;

public class HerokuappScenariosSteps {
    private static final Logger log = LogManager.getLogger(HerokuappScenariosSteps.class);
    Pages.PageHero pageHero = new Pages.PageHero(Hooks.driver);

    @Given("visitar en chrome la pagina web Herokuapp {string}")
    public void visitarHerokuapp(String url) {
        Logs.info("Abriendo la pagina web");
        Hooks.driver.get(url);
        System.out.printf(url);
        Assertions.assertEquals(url, "https://the-internet.herokuapp.com/");
    }


    @When("Seleccionar funcionalidad {string}") // este aplica para todos los escenarios ya que solo cambia el argumento
    public void seleccionarFuncionalidad(String funcionalidad) {

        List<String> menuAbTesting = pageHero.obtenerlinksMenu();

        Assertions.assertTrue(menuAbTesting.contains(funcionalidad));
        pageHero.seleccionarFuncionalidad(funcionalidad);
    }

    @Then("Validar que se cargue el titulo de la subpagina")
    public void validarTituloDeLaSubpagina() {
        String titulo = pageHero.esperarelementoAbtest();
        Assertions.assertTrue(titulo.contains("A/B Test"),
                "El título no contiene 'A/B Test', se encontró: " + titulo);
        System.out.printf("Ingresando a A/B Test ");
    }

    @And("Regresar al inicio")
    public void regresarAlInicio() {
        pageHero.volverPaginaAnterior();
        System.out.printf("Retornando a la pagina de inicio");
    }


    @Then("Validar que se puedan agregar y eliminar elementos")
    public void validarQueSePuedanAgregarYEliminarElementos() {
        pageHero.addElements();
        pageHero.addElements();
        pageHero.addElements();
        pageHero.removeElements();

    }

    @Then("ingresar usuario {string} y clave {string}")
    public void ingresarUsuarioYClave(String usuario, String clave) {

        pageHero.ingresarBasicAuth(usuario, clave);
    }

    @Then("Verificar todas las imagenes")
    public void verificarTodasLasImagenes() {
        pageHero.ImagenesBroken();
        Logs.info("validando imagenes rotas");
    }


    @Then("Seleccionar la opcion {string} y {string}")
    public void seleccionarLaOpcionY(String a, String b) {
        pageHero.seleccionarOpciones(a);
        System.out.println("Seleccionando opcion1");
        pageHero.seleccionarOpciones(b);
        System.out.println("Seleccionando opcion2");
    }


    @Then("Verificar botones dinamicos")
    public void verificarBotonesDinamicos() {
        pageHero.botonesdinamicos();
        Logs.info("validando botones dinamicos");
    }

    @And("Verificar acciones editar y eliminar")
    public void verificarAccionesEditarYEliminar() {
        // 1. Accionamos la fila (esto debería cambiar la URL automáticamente)
        pageHero.accionarFila("Iuvaret0", "edit");

        // 2. Obtenemos la URL REAL que tiene el navegador en este segundo
        String urlActual = Hooks.driver.getCurrentUrl();

        // 3. Validamos que la URL real termine en #edit
        Assertions.assertTrue(urlActual.endsWith("#edit"), "La URL no cambió a #edit tras el clic");
        System.out.println(urlActual);
        // 4. Repetimos para delete
        pageHero.accionarFila("Iuvaret1", "delete");
        String urlActualDelete = Hooks.driver.getCurrentUrl();
        Assertions.assertTrue(urlActualDelete.endsWith("#delete"), "La URL no cambió a #delete tras el clic");
        System.out.println(urlActualDelete);

        pageHero.accionarFila("Iuvaret6", "delete");
        String urlFila6 = Hooks.driver.getCurrentUrl(); // <--- Foto fresca de la URL
        Assertions.assertTrue(urlFila6.endsWith("#delete"), "La URL no cambió a #delete en la fila 6");
        System.out.println(urlFila6);
    }


    @Then("Marcar y desmarcar checks {string} y {string}")
    public void marcarYDesmarcarChecksY(String check1, String check2) {
        String textoRealCheck1 = pageHero.seleccionarChecks(check1);
        String textoRealCheck2 = pageHero.seleccionarChecks(check2);
        Assertions.assertTrue(textoRealCheck1.contains("1"), "NO ES EL CHECK CORRECTO SE ESPERABA EL 1");
        Assertions.assertTrue(textoRealCheck2.contains("2"), "NO ES EL CHECK CORRECTO SE ESPERABA EL 2");

    }

    @Then("Validar alerta {string} al hacer click derecho en el recuadro")
    public void validarAlertaAlHacerClickDerechoEnElRecuadro(String mensajeEsperado) {
        pageHero.hacerClickDerecho();
        String mensajeReal = pageHero.validarMensajeAlerta();
        Assertions.assertEquals(mensajeEsperado, mensajeReal, "El mensaje no es igual");
        System.out.println("Mensaje esperado ->" + mensajeEsperado);
        System.out.println("Mensaje Real ->" + mensajeReal);
    }


    @Then("Actualizar la pagina hasta que aparezca la opcion Gallery")
    public void actualizarLaPaginaHastaQueAparezcaLaOpcionGallery() {
        pageHero.refrescarHastaGallery();
    }

    @Then("Mover la imagen a en la posicion de b, y luego pasar la b a su posicion inicial")
    public void moverCuadros() {
        pageHero.arrastrarCuadros();
        log.info("Escenario para mover cuadros Drag and Drop");
    }

    @Then("Actualizar la pagina validar que el texto y las imagenes cambien")
    public void actualizarLaPaginaValidarQueElTextoYLasImagenesCambien() {
        pageHero.contenidoDinamico();
        log.info("Validando contenido dinamico");

    }

    @Then("Hacer click en el link click here y validar el cambio parcial de contenido")
    public void ClickEnElLinkClickHereYValidarCambioParcial() {
        pageHero.contenidoDinamicoParcial();
        log.info("Validando contenido parcial");
    }

    @Then("Habilitar el textbox, ingresar {string}")
    public void habilitarElTextboxIngresar(String caracteres) {
        pageHero.habilitarYEscribir(caracteres);
        log.info("ingresando caracteres al textbox");
    }

    @Then("Remover el checkbox y esperar el mensaje {string}")
    public void seleccionarElCheckboxYEsperarElMensaje(String mensaje) {
        pageHero.removerCheck(mensaje);
    }

    @And("Agregar el checkbox de nuevo y validar el mensaje {string}")
    public void agregarElCheckboxDeNuevoYValidarElMensaje(String mensajedinamico) {
        pageHero.agregarCheck(mensajedinamico);
    }
}
