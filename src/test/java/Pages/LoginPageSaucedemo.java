package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class LoginPageSaucedemo {

    private WebDriver driver;

    public LoginPageSaucedemo(WebDriver driver) {
        this.driver = driver;
    }

    //  Locators
    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("h3[data-test='error']");
    private By inventoryContainer = By.id("inventory_container");
    private By imagenProd = By.xpath("//img[@data-test='inventory-item-sauce-labs-backpack-img']");
    private By nombreProd = By.xpath("//div[@data-test='inventory-item-name']");
    private By orden = By.cssSelector(".product_sort_container");
    private By precio = By.className("inventory_item_price");
    private By socialLinks = By.cssSelector(".social a");
    // private By hipervinculoFacebook = By.xpath("//a[text()='Facebook']");
    // private By hipervinculoLinkedin = By.xpath("//a[text()='LinkedIn']");
    //  private By hipervinculoTwter = By.xpath("//a[text()='Twitter']");
    private By menu = By.id("react-burger-menu-btn");
    private By subMenuAbout = By.id("about_sidebar_link");
    private By subMenuLogout = By.id("logout_sidebar_link");

    //  Actions
    public void enterUsername(String username) {
        driver.findElement(usernameInput).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public void imagenProd() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        wait.until(ExpectedConditions.elementToBeClickable(imagenProd)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(nombreProd));
    }

    public void isInventoryPageDisplayed() {
        // Buscamos el elemento
        boolean estaDesplegado = driver.findElement(inventoryContainer).isDisplayed();
        System.out.println("El inventario es visible?: " + estaDesplegado);
        Assertions.assertTrue(estaDesplegado, "¡El contenedor del inventario no se cargó correctamente!");
    }

    public String obtenerNombreProducto() {
        return driver.findElement(nombreProd).getText();
    }

    public void seleccionarOrden() {
        driver.findElement(orden).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//option[2]"))).click();
        try {
            Thread.sleep(2000); // pausa de 2 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(nombreProd));

    }

    public List<WebElement> seleccionarFiltroPrecio() { // SE USA LIST DEBIDO A QUE PRECIO AROJA VARIOS ELEMENTOS CON EL MISMO LOCATOR
        driver.findElements(precio);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//option[3]"))).click();
        try {
            Thread.sleep(2000); // pausa de 2 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(nombreProd));

        return driver.findElements(precio);

    }

    public List<String> seleccionarHipervinculos() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(socialLinks));
        // wait.until(ExpectedConditions.visibilityOfElementLocated(hipervinculoLinkedin));
        //wait.until(ExpectedConditions.visibilityOfElementLocated(hipervinculoTwter));

        List<WebElement> links = driver.findElements(socialLinks);

        List<String> hrefs = new ArrayList<>();

        for (WebElement link : links) {
            hrefs.add(link.getAttribute("href"));
        }
        return hrefs;

        //links.add(driver.findElement(hipervinculoFacebook).getAttribute("href"));
// links.add(driver.findElement(hipervinculoLinkedin).getAttribute("href"));
//links.add(driver.findElement(hipervinculoTwter).getAttribute("href"));

// return links;
    }

    public void seleccionarMenu() {
        driver.findElement(menu).click();
    }

    public String obtenerHrefSubmenuAbout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement aboutLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(subMenuAbout)
        );

        return aboutLink.getAttribute("href");
    }

    public void seleccionarLogout() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(subMenuLogout)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        try {
            Thread.sleep(2000); // pausa de 2 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void escribirEnMayusculas() {
        WebElement inputUsuario = driver.findElement(usernameInput);

        Actions actions = new Actions(driver);

        actions.moveToElement(inputUsuario)
                .click()  // focus del elemento
                .sendKeys("r")
                .keyDown(Keys.SHIFT)       // Presiona y mantiene SHIFT (image_d1e287.png)
                .sendKeys("osi automation") // Al estar SHIFT abajo, se escribe: ROSI AUTOMATION
                .keyUp(Keys.SHIFT)         // Suelta la tecla SHIFT

                .build()
                .perform();        // Ejecuta toda la gracia


    }

    public void hacerScrollInfinito(int vecesABajar) {

/* scroll sencillo
        Actions actions = new Actions(driver);
        actions.scrollToElement(driver.findElement(socialLinks)).perform(); */
        //........................... para scroll infinito...

        //  Casteamos el driver a JavascriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;

        System.out.println("Iniciando el Scroll...");

        for (int i = 0; i < vecesABajar; i++) {

            // Este comando de JS le dice al navegador: "Muévete al final de la ventana actual"
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

            System.out.println("Scroll abajo número: " + (i + 1));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.visibilityOfElementLocated(socialLinks));
            System.out.println("Elementos del footer localizados exitosamente.");

        }
    }

    public void cookieExiste() {
        Set<Cookie> misCookies = driver.manage().getCookies(); // pedimos las cookies a selenium
        System.out.println("El total de cookies es : " + misCookies.size());

        for (Cookie ck : misCookies) {
            System.out.println("El nombre de la cookie : " + ck.getName());
            System.out.println("El value de la cookie : " + ck.getValue());
            System.out.println("El value de la cookie : " + ck.getExpiry());
            System.out.println("------------------------------------");
        }

    }

    public void cookieEliminada() {
        Set<Cookie> misCookies = driver.manage().getCookies(); // pedimos las cookies a selenium
        System.out.println("El total de cookies es : " + misCookies.size());
        driver.manage().deleteAllCookies();

        Set<Cookie> misCookiesdos = driver.manage().getCookies();
        System.out.println("El total de cookies es : " + misCookiesdos.size());
        Assertions.assertEquals(0, misCookiesdos.size());
    }

    public void inyectarCookie() {
        Cookie sessionCookie = new Cookie.Builder("session-username", "standard_user")
                .domain("www.saucedemo.com")
                .path("/")
                .build();

        driver.manage().addCookie(sessionCookie);
        Set<Cookie> nuevaCookies = driver.manage().getCookies(); // pedimos las cookies a selenium
        System.out.println("El total de cookies es : " + nuevaCookies.size());

    }

    public void validarCookieSigueViva() {

        Cookie cookieGuardada = driver.manage().getCookieNamed("session-username");

        // Validamos que NO sea nula (es decir, que Selenium la inyectó correctamente)
        Assertions.assertNotNull(cookieGuardada, "¡La cookie no se pudo inyectar en el navegador!");

        // Validamos que tenga el valor correcto
        Assertions.assertEquals("standard_user", cookieGuardada.getValue());
        System.out.println("Validación Exitosa: La cookie existe y su valor es: " + cookieGuardada.getValue());
    }
}








