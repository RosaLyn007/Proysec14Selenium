package Pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageShadowDom {
    private WebDriver driver;

    public PageShadowDom(WebDriver driver) {
        this.driver = driver;
    }

    //locators
    private By shadow1 = By.cssSelector("shop-app");
    private By shadow2 = By.cssSelector("iron-pages");
    private By shadow3 = By.cssSelector("shop-list[name='list']");
    private By shadow4 = By.cssSelector("header span");
    private By menuLadies = By.cssSelector("app-header div#tabContainer shop-tabs shop-tab a[href='/list/ladies_outerwear']");

    //metodos

    public void seleccionarProductosParaMujer() {
        // ruta para encontrar el elemento Ladies Outerwear

        System.out.println("Ejecutando clic directo en el menú de damas...");

        // Entramos a la capa principal del sitio (La única sombra real aquí)
        WebElement puerta1 = driver.findElement(shadow1);
        SearchContext llave1 = puerta1.getShadowRoot();

        try {
            //  Pausa de 2 segundos para que Polymer termine de dibujar el menú dinámico
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Buscamos el enlace final usando la primera llave y le damos clic de una
        WebElement botonLadies = llave1.findElement(menuLadies);
        botonLadies.click();
        System.out.println("Se ingreso a la opcion Ladies Outerwear, con exito");
        try {
            // Pausa de 2 segundos para ver el resultado del clic :D
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void validarQueSeListenLosProductosParaMujer() {
        try {
            // Pausa de 2 segundos para ver el resultado del clic :D
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
            // Romper la primera capa
            WebElement shopAppHost = driver.findElement(shadow1);
            SearchContext llaveUno = shopAppHost.getShadowRoot();

            //  Romper la segunda capa (iron-pages) dentro de la primera sombra
            WebElement ironPagesHost = llaveUno.findElement(shadow2);
            SearchContext llaveDos = ironPagesHost.getShadowRoot();
// espera para que carguen los elementos dinamicos
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Le decimos al wait que busque el shadow3 ESPECiFICAMENTE dentro de la llaveDos 'Lambda'
            //Espera Lambda usando un condicional explícito
            wait.until(d -> {
                WebElement el = llaveDos.findElement(shadow3);
                return el.isDisplayed() ? el : null;
            });
            // Romper la tercera capa (shop-list) dentro de la segunda sombra
            WebElement shopListHost = llaveDos.findElement(shadow3);
            SearchContext shadowRoot3 = shopListHost.getShadowRoot();

            // Localizar el span final que contiene el texto de los ítems
            WebElement itemsLabel = shadowRoot3.findElement(shadow4);

            // Extraer el texto y hacer tu validación
            String textoItems = itemsLabel.getText();
            System.out.println("Texto encontrado: " + textoItems);

            Assertions.assertTrue(textoItems.contains("items"),
                    "No se cargo la lista de productos!" + textoItems + "'");
        }
    }
}




