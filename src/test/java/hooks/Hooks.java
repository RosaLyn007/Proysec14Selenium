package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import utilities.Logs;
import utilities.WebDriverProvider;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class Hooks {
    public static WebDriver driver;

    @BeforeAll
    public static void beforeAll() {
        Logs.debug("before all");
    }

    @AfterAll
    public static void afterAll() {
        Logs.debug("afterall");

    }

    @Before
    public static void before(Scenario scenario) {
        Logs.info("Inicializando escenario: %s", scenario.getName());

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-notifications"); //Bloquea esos pop-ups/ recibir notificaciones de este sitio?
        options.addArguments("--disable-infobars"); // Desactiva la barrita antigua que salía arriba y decía "Chrome está siendo controlado...
        options.addArguments("--disable-save-password-bubble"); // evita la ventana para guardar contraseña
        options.addArguments("--disable-password-manager-reauthentication"); // evita permisos adicionales si detecta que estás metiendo contraseñas
        options.addArguments("--incognito");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false); //Apaga el servicio que ofrece guardar credenciales.
        prefs.put("profile.password_manager_enabled", false); // Desactiva por completo el administrador de contraseñas.
        prefs.put("profile.password_manager_leak_detection", false); // Desactiva el aviso de "esta contraseña ha sido expuesta en una brecha de seguridad".

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options); // nace chrome con todas las configuraciones de arriba

        driver.manage().window().maximize();
        Logs.debug("Borrando cookies");
        driver.manage().deleteAllCookies();

        Logs.debug("Asignando driver al WebDriverProvider");
        new WebDriverProvider().set(driver);
    }

    @After
    public static void after(Scenario scenario) {
        Logs.info(
                "Finalizando escenario: %s - estado: %s",
                scenario.getName(),
                scenario.getStatus()
        );
        if (scenario.isFailed()) {

            //  Screenshot bytes
            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", "Failure Screenshot");

            //  Page Source
            String pageSource = driver.getPageSource();

            scenario.attach(pageSource.getBytes(), "text/html", "Page Source");

            //  Screenshot archivo
            try {
                String screenshotPath = "target/screenshots/"
                        + scenario.getName().replaceAll(" ", "_") + ".png";

                Files.createDirectories(Paths.get("target/screenshots"));
                Files.write(Paths.get(screenshotPath), screenshot);

            } catch (IOException e) {
                Logs.info("Error guardando screenshot: %s", e.getMessage());
            }

            //  Page Source archivo
            try {
                String pageSourcePath = "target/pagesource/"
                        + scenario.getName().replaceAll(" ", "_") + ".html";

                Files.createDirectories(Paths.get("target/pagesource"));
                Files.write(Paths.get(pageSourcePath), pageSource.getBytes());

            } catch (IOException e) {
                Logs.info("Error guardando page source: %s", e.getMessage());
            }
        }
        if (driver != null) { //Si el driver fue creado… entonces haz lo que sigue, si no se hace puede fallar por varios motivos
            driver.quit();
        }


    }
}
