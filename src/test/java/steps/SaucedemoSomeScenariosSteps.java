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

public class SaucedemoSomeScenariosSteps {

    private static final Logger log = LogManager.getLogger(SaucedemoSomeScenariosSteps.class);
    pages.LoginPageSaucedemo loginPage = new pages.LoginPageSaucedemo(Hooks.driver);

    @Given("visitar la pagina {string}")
    public void visitarLaPagina(String url) {
        Hooks.driver.get(url);


    }

    @When("Ingresar usuario {string} y clave {string} validos e ingresar")
    public void LoginValido(String username, String password) {

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

    }


    @Then("visualizar la pagina de inicio")
    public void visualizarInicio() {
        Assertions.assertTrue(
                Hooks.driver.getCurrentUrl().contains("inventory"),
                "No ingresó correctamente"
        );

    }

    @When("ingresar usuario {string} y clave {string} invalidos e intentar ingresar")
    public void LoginInvalido(String username, String password) {
        System.out.println("ENTRÉ AL STEP INVALIDO");
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

    }


    @Then("visualizar mensaje de error")
    public void visualizarMensajeError() {

        String mensajeReal = loginPage.getErrorMessage();

        Assertions.assertTrue(
                mensajeReal.contains("Epic sadface"),
                "El mensaje de error no es correcto"
        );
    }


    @When("Ingresar usuario {string} y clave {string}")
    public void ingresarUsuarioYClave(String usuario, String clave) {
        loginPage.enterUsername(usuario);
        loginPage.enterPassword(clave);
        loginPage.clickLogin();

    }

    @Then("seleccionar un producto y ver el detalle")
    public void seleccionarProducto() {
        loginPage.imagenProd();
        String nombreProducto = loginPage.obtenerNombreProducto();
        System.out.println("ENTRÉ A VALIDAR EL NAME DEL PRODUCTO");
        Assertions.assertEquals("Sauce Labs Backpack", nombreProducto);


    }

    @Then("Ingresar filtro y validar la informacion.")
    public void ingresarFiltro() {
        loginPage.seleccionarOrden();
    }

    @Then("Ingresar filtro de precio y validar la informacion.")
    public void filtroPrecio() {

        final var precios = loginPage.seleccionarFiltroPrecio();

        double primerPrecio = Double.parseDouble(
                precios.get(0).getText().replace("$", "")
        );

        double ultimoPrecio = Double.parseDouble(
                precios.get(precios.size() - 1).getText().replace("$", "")
        );
        System.out.println("ENTRÉ A VALIDAR EL PRECIO");
        Assertions.assertEquals(7.99, primerPrecio);
        Assertions.assertEquals(49.99, ultimoPrecio);
        Logs.info("SE VALIDAN LOS PRECIOS CORRECTAMENTE");
    }

    @Then("validar los iconos de redes sociales externas")
    public void validarhipervinculosExternas() {

        List<String> links = loginPage.seleccionarHipervinculos();

        Assertions.assertEquals("https://www.facebook.com/saucelabs", links.get(1));
        Assertions.assertEquals("https://www.linkedin.com/company/sauce-labs/", links.get(2));
        Assertions.assertEquals("https://twitter.com/saucelabs", links.get(0));
    }

    @Then("Seleccionar menu about verificar link")
    public void seleccionarMenuAbout() {
        loginPage.seleccionarMenu();
        String actualHref = loginPage.obtenerHrefSubmenuAbout();
        Assertions.assertEquals(actualHref, "https://saucelabs.com/");
        Logs.info("validando href about");
    }

    @Then("Seleccionar menu logout verificar link")
    public void seleccionarMenuLogout() {
        loginPage.seleccionarMenu();
        loginPage.seleccionarLogout();
        String actualurl = Hooks.driver.getCurrentUrl();
        Assertions.assertEquals(
                actualurl, "https://www.saucedemo.com/");
        System.out.println(actualurl);
    }

    @When("Ingresar usuario en mayusculas y minusculas")
    public void ingresarUsuarioEnMayusculasYMinusculas() {
        loginPage.escribirEnMayusculas();
    }

    @Then("hacer Scroll a la pagina inicial")
    public void hacerScrollALaPaginaInicial() {
        loginPage.hacerScrollInfinito(1);
        // loginPage.hacerScrollInfinito(); para scroll sencillo
    }

    @Then("Validar la existencia de la cookie")
    public void validarLaExistenciaDeLaCookie() {
        loginPage.cookieExiste();
        log.info("Terminando validacion cookie existente");

    }

    @And("Eliminar la cookie de sesión en ejecicion")
    public void eliminarLaCookieDeSesiónEnEjecicion() {
        loginPage.cookieEliminada();
        log.info("Eliminacion cookie con exito");

    }

    @When("inyecto una cookie de sesión válida de SauceDemo")
    public void inyectoUnaCookie() {
        loginPage.inyectarCookie();
        log.info("creando cookie con exito");
    }


    @Then("validar que la cookie este creada")
    public void validarQueLaCookieEsteCreada() {
        loginPage.validarCookieSigueViva();
        log.info("validando que la cookie creada siga viva");
    }
}




