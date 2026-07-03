package Pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class PageHero {

    private WebDriver driver;

    public PageHero(WebDriver driver) {
        this.driver = driver;
    }

    //  Locators
    //dynamic locator strategy
    private By funcionalidades = By.cssSelector("ul li a"); //captura todos los link del menu
    //locator
    private By tituloSubPagAb = By.cssSelector("div h3");
    private By addElements = By.xpath("//div/button[text()='Add Element']");
    private By removeElements = By.cssSelector(".added-manually");
    private By brokenImages = By.cssSelector(".example img");
    private By dropdown = By.id("dropdown");
    // locators con ids dinamicos dom desafiante
    private By btnAzul = By.cssSelector("a.button:not(.alert):not(.success)");
    private By btnRojo = By.cssSelector("a.button.alert");
    private By btnVerde = By.cssSelector("a.button.success");

    private By elementoA = By.id("column-a");
    private By elementoB = By.id("column-b");

    private By textoUno = By.xpath("(//div[@class='large-10 columns'])[1]");
    private By imagenUno = By.xpath("(//div[@class='large-2 columns'])[1]/img");
    private By contenidoParcial = By.linkText("click here");

    private By botonEnable = By.xpath("//button[text()='Enable']");
    private By textBox = By.xpath("//form[@id='input-example']/input");
    private By botonRemove = By.xpath("//button[text()='Remove']");
    private By checkDynamic = By.xpath("//input[@type='checkbox']");
    private By mensajeDynamic = By.xpath("//form[@id='checkbox-example']//p[@id='message']");
    private By botonAdd = By.xpath("//button[text()='Add']");

    //metodos
    public List<String> obtenerlinksMenu() {

        List<WebElement> links = driver.findElements(funcionalidades);

        List<String> textos = new ArrayList<>();

        for (WebElement link : links) {
            textos.add(link.getText());
        }

        return textos;
    }

    public void seleccionarFuncionalidad(String texto) {

        List<WebElement> links = driver.findElements(funcionalidades);

        for (WebElement link : links) {

            if (link.getText().equals(texto)) {
                link.click();
                return;
            }
        }

        throw new RuntimeException("No se encontró la funcionalidad: " + texto);
    }

    public String esperarelementoAbtest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement tituloab = wait.until(ExpectedConditions.visibilityOfElementLocated(tituloSubPagAb));

        return tituloab.getText();
    }

    public void volverPaginaAnterior() {
        driver.navigate().back();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(funcionalidades));

    }

    public void addElements() {
        driver.findElement(addElements).click();
    }

    public void removeElements() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(removeElements));

        List<WebElement> botones = driver.findElements(removeElements);
        // if (!botones.isEmpty()) {  // este es solo para que elimine el priimero
        //     botones.get(0).click();
        //   }

        // for (int i = 0; i < botones.size(); i++) {  // este elimina todas
        //      botones.get(i).click();
        //  }

        for (WebElement boton : botones) { // este tambien elimina todos pero es para hacer lo mismo en cada borton, es mas amigable
            boton.click();
        }
    }

    public void ingresarBasicAuth(String usuario, String clave) {
        driver.get("https://" + usuario + ":" + clave + "@the-internet.herokuapp.com/basic_auth");
        /*try {
            Thread.sleep(2000); // pausa de 2 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }*/
    }

    public List<String> ImagenesBroken() {
        // 1. Buscamos todas las imágenes
        List<WebElement> imgs = driver.findElements(brokenImages);

        // 2. Creamos la "bolsa" vacía para guardar los resultados (Instanciamos la lista)
        List<String> rotas = new ArrayList<>();

        // 3. El bucle para revisar una por una
        for (WebElement img : imgs) {
            // Si el ancho es 0, es porque no cargó
            if (img.getAttribute("naturalWidth").equals("0")) {
                // Agregamos el src a nuestra bolsa de fallos
                rotas.add(img.getAttribute("src"));
            }
        }

        // 4. Imprimimos el resultado final para ver qué encontramos
        System.out.println("Imágenes rotas encontradas: " + rotas);

        // 5. Retornamos la lista completa
        return rotas;
    }

    public void seleccionarOpciones(String valueopcion) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdown));
        Select select = new Select(driver.findElement(dropdown));
        List<WebElement> opciones = select.getOptions();
        for (WebElement opcion : opciones) {
            // Aquí usamos la variable que entró por el paréntesis
            if (opcion.getAttribute("value").equals(valueopcion)) {

                opcion.click();
                break; // Detenemos el for porque ya lo encontramos

            }

        }
    }

    public void botonesdinamicos() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(btnAzul)).click();
        wait.until(ExpectedConditions.elementToBeClickable(btnRojo)).click();
        wait.until(ExpectedConditions.elementToBeClickable(btnVerde)).click();
    }

    public void accionarFila(String nombreFila, String accion) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // 1. Creamos el String con los huecos (%s) y los llenamos con las variables
        String xpathFinal = String.format("//td[contains(text(),'%s')]/../td/a[text()='%s']", nombreFila, accion);

        // 2. Convertimos ese String en un localizador real "By" justo antes de usarlo
        By locatorDinamico = By.xpath(xpathFinal);

        // 3. Lo usamos con el wait y el click
        wait.until(ExpectedConditions.elementToBeClickable(locatorDinamico)).click();
    }

    public String seleccionarChecks(String indice) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement checks = driver.findElement(By.xpath("//form[@id='checkboxes']/input[" + indice + "]"));
        // . Capturamos el texto del PADRE (el formulario) para obtener las etiquetas
        wait.until(ExpectedConditions.elementToBeClickable(checks)).click();
        WebElement formulario = driver.findElement(By.id("checkboxes"));
        String textoCompleto = formulario.getText();
        if (!checks.isSelected()) {
            checks.click();
            System.out.println("seleccionando el check" + indice);

        } else {
            checks.click();
            System.out.println("desmarcando check" + indice);

        }
        return textoCompleto;
    }

    // MENU CONTEXT ALERTA JAVA SCRIPT
    public void hacerClickDerecho() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement cuadro = driver.findElement(By.id("hot-spot"));
        wait.until(ExpectedConditions.elementToBeClickable(cuadro));
        Actions actions = new Actions(driver);
        actions.contextClick(cuadro).perform(); // .perform() es el que ejecuta la acción CONTEXcLIK ES EL CLIC DERECHO
    }

    public String validarMensajeAlerta() {
        //  Esperamos a que la alerta esté presente
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());

        //  Cambiamos el foco de Selenium a la alerta
        Alert alerta = driver.switchTo().alert();

        // Capturamos el texto (lo que tú quieres validar)
        String textoAlerta = alerta.getText();

        // 4. Aceptamos la alerta (para que se cierre)
        alerta.accept();

        return textoAlerta;
    }

    public void refrescarHastaGallery() {

        boolean encontrado = false;
        while (!encontrado) {
            // Buscamos si el elemento "Gallery" existe en la lista de botones
            List<WebElement> botonGallery = driver.findElements(By.linkText("Gallery"));

            if (botonGallery.size() > 0) {
                encontrado = true;
                System.out.println("¡Botón Gallery encontrado!");
                try {
                    Thread.sleep(2000); // pausa de 2 segundos
                } catch (InterruptedException e) {
                    e.printStackTrace();

                }
            } else {
                driver.navigate().refresh();
                System.out.println("Refrescando...");
            }
        }
    }

    public void arrastrarCuadros() {

        WebElement cuadroA = driver.findElement(elementoA);
        WebElement cuadroB = driver.findElement(elementoB);

        // Usamos nuestra herramienta de "motricidad fina"
        Actions robotMover = new Actions(driver);

        // 3. Ejecutamos la acción: Arrastra A y suéltalo en B
        robotMover.dragAndDrop(cuadroA, cuadroB).perform(); // dragAndDrop es un metodo de la clase Actions automatiza el arrastar
        System.out.println(" se mueve cuadro A a la posicion B");
        robotMover.dragAndDrop(cuadroB, cuadroA).perform();
        System.out.println(" se mueve cuadro B a la posicion A");
    }

    public void contenidoDinamico() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(textoUno));

        String textoAntes = driver.findElement(textoUno).getText();
        System.out.println("Contenido primer texto antes de refrescar " + textoAntes);

        String imagenAntes = driver.findElement(imagenUno).getAttribute("src");
        System.out.println("imagen antes " + imagenAntes);
        driver.navigate().refresh();

        String textoDespues = driver.findElement(textoUno).getText();
        System.out.println("Contenido primer texto despues de refrescar " + textoDespues);

        String imagenDespues = driver.findElement(imagenUno).getAttribute("src");
        System.out.println("imagen despues " + imagenDespues);

        Assertions.assertNotEquals(textoAntes, textoDespues, "¡El texto no cambió, no es dinámico!");
        Assertions.assertNotEquals(imagenAntes, imagenDespues, "¡la imagen es igual!");
    }

    public void contenidoDinamicoParcial() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(textoUno));

        String textoAntes = driver.findElement(textoUno).getText();
        System.out.println("Contenido primer texto antes de refrescar " + textoAntes);

        String imagenAntes = driver.findElement(imagenUno).getAttribute("src");
        System.out.println("imagen antes " + imagenAntes);
        driver.findElement(contenidoParcial).click();

        String textoDespues = driver.findElement(textoUno).getText();
        System.out.println("Contenido primer texto despues de refrescar " + textoDespues);

        String imagenDespues = driver.findElement(imagenUno).getAttribute("src");
        System.out.println("imagen despues " + imagenDespues);

        Assertions.assertNotEquals(textoAntes, textoDespues, "¡Texto parcial sin cambios!");
        Assertions.assertNotEquals(imagenAntes, imagenDespues, "¡Cambio parcial en imagenes sin cambios!");
    }

    public void habilitarYEscribir(String caracteres) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(botonEnable).click();
        System.out.println("Se hizo clic en Enable, esperando a que se habilite...");

        // ESPERA CRÍTICA: Esperamos a que el textbox sea interactuable/clicable
        wait.until(ExpectedConditions.elementToBeClickable(textBox));

        //Ahora que está libre, escribimos el texto seguro
        driver.findElement(textBox).sendKeys(caracteres);
        System.out.println("¡Texto ingresado con éxito!");
    }

    public void removerCheck(String mensaje) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(checkDynamic).click();
        System.out.println("Se ha seleccionado el check.");

        wait.until(ExpectedConditions.elementToBeClickable(botonRemove)).click();
        System.out.println("Se ha seleccionado el boton Remove.");

        String texto = wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeDynamic)).getText();
        Assertions.assertEquals(mensaje, texto, "los mensajes no son iguales"); //Assertions.assertEquals(esperado, actual, mensajeDeError);
        System.out.println("texto obtenido " + texto + "texto del escenario " + mensaje);
    }

    public void agregarCheck(String mensajeAgregar) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(botonAdd)).click();
        System.out.println("Se ha seleccionado el boton Agregar.");

        String texto = wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeDynamic)).getText();
        Assertions.assertEquals(mensajeAgregar, texto, "los mensajes no son iguales"); //Assertions.assertEquals(esperado, actual, mensajeDeError);
        System.out.println("texto obtenido " + texto + "texto del escenario " + mensajeAgregar);
    }


}



