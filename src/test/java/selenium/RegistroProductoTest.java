package selenium;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistroProductoTest {

    private static final String ALUMNO = "Jeremy Calderon Chavez";
    private static final String CODIGO = "I202500542";
    private static final String URL = "http://localhost:8080/productos";

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() throws IOException {
        if (driver != null) {
            byte[] captura = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path carpeta = Paths.get("evidencias");
            Files.createDirectories(carpeta);
            Files.write(carpeta.resolve("P3_registro_producto.png"), captura);
            driver.quit();
        }
    }

    @Test
    @DisplayName("Registrar un producto nuevo y verificarlo en el listado")
    void registrarProducto() {
        String nombreProducto = "Producto " + System.currentTimeMillis();

        driver.get(URL);
        wait.until(ExpectedConditions.elementToBeClickable(By.id("btnNuevo"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nombre"))).sendKeys(nombreProducto);
        driver.findElement(By.id("precio")).sendKeys("89.90");
        driver.findElement(By.id("stock")).sendKeys("15");
        driver.findElement(By.id("btnGuardar")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tablaProductos")));
        List<WebElement> nombres = driver.findElements(By.xpath("//table[@id='tablaProductos']/tbody/tr/td[2]"));
        boolean registrado = nombres.stream().anyMatch(td -> td.getText().equals(nombreProducto));

        System.out.println("Alumno: " + ALUMNO + " – " + CODIGO + " | Producto registrado: " + nombreProducto);
        assertTrue(registrado, "El producto " + nombreProducto + " no aparece en el listado");
    }
}
