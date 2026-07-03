package utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class FileManager {
    private static final String screenshotPath = "src/test/resources/screenshots";

    private static void getScreenshot(String screenshotName) {
        Logs.debug("Tomando Screenshot");

        final var screenshotFile = ((TakesScreenshot) new WebDriverProvider().get()).getScreenshotAs(OutputType.FILE);

        final var path = String.format("%s/%s.png", screenshotPath, screenshotName);

        // try {
        //      FileUtils.copyFile(screenshotFile, new File(path));
        // } catch (IOException ioException) {
        //     Logs.error("Error tomar screenshot; %s", ioException.getLocalizedMessage());
        //   }
    }
}
