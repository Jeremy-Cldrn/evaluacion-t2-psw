package cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaginaConfirmacion extends Pagina {

    private By mensajeConfirmacion = By.className("complete-header");

    public PaginaConfirmacion(WebDriver driver) {
        super(driver);
    }

    public String obtenerMensajeConfirmacion() {
        WebDriverWait wait = new WebDriverWait(this.getDriver(), Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeConfirmacion)).getText();
    }
}
