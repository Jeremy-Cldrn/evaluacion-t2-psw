package cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaginaCheckout extends Pagina {

    private By nombreTextBox = By.id("first-name");
    private By apellidoTextBox = By.id("last-name");
    private By codigoPostalTextBox = By.id("postal-code");
    private By continueButton = By.id("continue");

    public PaginaCheckout(WebDriver driver) {
        super(driver);
    }

    public void ingresarDatos(String nombre, String apellido, String codigoPostal) {
        WebDriverWait wait = new WebDriverWait(this.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(nombreTextBox)).sendKeys(nombre);
        this.getDriver().findElement(apellidoTextBox).sendKeys(apellido);
        this.getDriver().findElement(codigoPostalTextBox).sendKeys(codigoPostal);
    }

    public void clickContinuar() {
        this.getDriver().findElement(continueButton).click();
    }
}
