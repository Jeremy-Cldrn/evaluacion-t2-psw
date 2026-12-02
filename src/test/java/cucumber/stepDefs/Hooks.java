package cucumber.stepDefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class Hooks {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        return driver;
    }

    @Before
    public void setUp() {
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @After
    public void tearDown(Scenario scenario) throws IOException {
        if (driver != null) {
            byte[] captura = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(captura, "image/png", scenario.getName());
            Path carpeta = Paths.get("evidencias");
            Files.createDirectories(carpeta);
            Files.write(carpeta.resolve(scenario.getName().replaceAll("[^a-zA-Z0-9]+", "_") + ".png"), captura);
            driver.quit();
            driver = null;
            System.out.println("tearDown");
        }
    }
}
