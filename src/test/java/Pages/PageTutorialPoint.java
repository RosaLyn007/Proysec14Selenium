package Pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageTutorialPoint {

    private WebDriver driver;

    public PageTutorialPoint(WebDriver driver) {
        this.driver = driver;
    }

    //locators
    //Browser Windows
    // Variable global para recordar la página de inicio
    private String ventanaOriginal;
    private By botonNewTab = By.xpath("//button[text()='New Tab']");
    private By textoPestana = By.xpath("//h1[contains(text(),'New')]");
    private By botonNewWindow = By.xpath("//button[text()='New Window']");
    private By opcionNestedFrames = By.xpath("//a[@href='nestedframes.php']");
    private By frameUno = By.cssSelector("#frame1");

    private By uploadFile = By.id("uploadFile");

    private By datePicker1 = By.cssSelector("#datetimepicker1");
    private By datePicker2 = By.cssSelector("#datetimepicker2");

    //Metodos

    public void seleccionarNuevaPestana(String textoOpcion) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String textoBoton = wait.until(ExpectedConditions.visibilityOfElementLocated(botonNewTab)).getText();
        Assertions.assertEquals(textoOpcion, textoBoton, "La opcion ya no se llama New Tab");
        wait.until(ExpectedConditions.elementToBeClickable(botonNewTab)).click();

        System.out.println("Se hizo clic en New Tab.");

    }


    public void nuevaPestanaVentana() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // GUARDAR LA PESTAÑA ORIGINAL: Guardamos el ID de donde estamos parados ahorita
        ventanaOriginal = driver.getWindowHandle();
        System.out.println("ID de la ventana original: " + ventanaOriginal);

        // EL SALTO MaGICO: Obtenemos la lista de TODAS las pestañas abiertas (plural)
        // Usamos un bucle 'for' para recorrerlas
        for (String ventanaActual : driver.getWindowHandles()) {
            // Si el ID de la ventana que está revisando NO es el de la original...
            if (!ventanaActual.equals(ventanaOriginal)) {
                // ¡Le decimos a Selenium que mueva sus ojos a esa nueva ventana!
                driver.switchTo().window(ventanaActual);
                System.out.println("Selenium cambio de ventana o pestaña con ID: " + ventanaActual);
                break; // Rompemos el bucle porque ya encontramos la nueva
            }

        }
        System.out.println("¡Estamos listos en la nueva pestaña!");
        String lblPestana = wait.until(ExpectedConditions.visibilityOfElementLocated(textoPestana)).getText();
        Assertions.assertTrue(lblPestana.contains("New"), "El label de la pestaña o ventana no posee la palabra new");
        //Assertions.assertEquals(esperado, actual, mensajeDeError);
    }

    ;

    public void regresarAVentanaOriginal() {
        // Le decimos a Selenium que vuelva a poner sus ojos en la página de inicio
        driver.switchTo().window(ventanaOriginal);
        System.out.println("¡Robot de regreso en la página original!");
    }

    public void seleccionarNuevaVentana(String textoOpcion) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String textoBoton = wait.until(ExpectedConditions.visibilityOfElementLocated(botonNewWindow)).getText();
        Assertions.assertEquals(textoOpcion, textoBoton, "La opcion ya no se llama New Window");
        wait.until(ExpectedConditions.elementToBeClickable(botonNewWindow)).click();

        System.out.println("Se hizo clic en New Window.");


    }

    public void opcionNestedFrames() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(opcionNestedFrames)).click();
        System.out.println("Se hizo clic en Nested Frames");

    }

    public void validacionframe(String labelEsperado) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Saltamos al frame Hijo (dentro del padre)
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameUno));
        System.out.println("Cambiado al frame Uno");

        // Ahora sí, el elemento es visible y podemos capturar el texto
        String labelActual = wait.until(ExpectedConditions.visibilityOfElementLocated(textoPestana)).getText();

        Assertions.assertEquals(labelEsperado, labelActual, "El texto del iframe no coincide");
        System.out.println("validacion de label exitosa" + labelActual);

        // SIEMPRE regresar al contenido principal de la página al terminar
        driver.switchTo().defaultContent();
        System.out.println("Regresamos al contenido principal");

    }


    public void subirArchivoRutaRelativa() {
        String rutaProyecto = System.getProperty("user.dir");

        String rutaCompletaArchivo = rutaProyecto + "/src/test/resources/files/imagen-prueba-upload.png";
        System.out.println("La ruta madre del archivo es : " + rutaCompletaArchivo);
// Se lo enviamos al input de Selenium
        driver.findElement(uploadFile).sendKeys(rutaCompletaArchivo);

    }


    public void validarNombreArchivoEnPantalla() {
        //  Apuntamos al mismo input que usamos para subirlo por que el html no guarda el texto de la imagen
        WebElement input = driver.findElement(uploadFile);

        //  Le pedimos el valor interno del atributo "value"
        String valorInterno = input.getAttribute("value");
        System.out.println("El valor interno del input es: " + valorInterno);


        //  Validamos que contenga el nombre de la imagen
        Assertions.assertTrue(valorInterno.contains("imagen-prueba-upload.png"),
                "El archivo no aparece cargado en el input!");

        System.out.println("¡Validación Exitosa! El navegador confirma que el archivo está seleccionado.");
    }

    public void seleccionarDataPicker(String fechaA, String fechaB) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Primer DatePicker
        WebElement fechaUno = wait.until(ExpectedConditions.presenceOfElementLocated(datePicker1));
        js.executeScript("arguments[0].value = arguments[1];", fechaUno, fechaA);

        // Segundo DatePicker
        WebElement fechaDos = wait.until(ExpectedConditions.presenceOfElementLocated(datePicker2));
        js.executeScript("arguments[0].value = arguments[1];", fechaDos, fechaB);


        /*WebElement fechaUno = wait.until(ExpectedConditions.elementToBeClickable(datePicker1));
        fechaUno.click();
        fechaUno.sendKeys(fechaA + Keys.ENTER);

        WebElement fechaDos = wait.until(ExpectedConditions.elementToBeClickable(datePicker2));
        fechaDos.click();

        fechaDos.sendKeys(fechaB + Keys.ENTER); */


    }

    public String ObtenerValorFechaUno() {
        return driver.findElement(datePicker1).getAttribute("value");

    }

    public String ObtenerValorFechaDos() {
        return driver.findElement(datePicker2).getAttribute("value");

    }
}


