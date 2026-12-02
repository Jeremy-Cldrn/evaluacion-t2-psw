package cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaginaLogin extends Pagina {

    private By usernameTextBox = By.id("user-name");
    private By passwordTextBox = By.id("password");
    private By loginButton = By.id("login-button");
    private By mensajeError = By.cssSelector("[data-test=\"error\"]");

    public PaginaLogin(WebDriver driver) {
        super(driver);
        this.getDriver().get("https://www.saucedemo.com/");
    }

    public void ingresarUsername(String username) {
        this.getDriver().findElement(usernameTextBox).sendKeys(username);
    }

    public void ingresarPassword(String password) {
        this.getDriver().findElement(passwordTextBox).sendKeys(password);
    }

    public void clickBotonLogin() {
        this.getDriver().findElement(loginButton).click();
    }

    public void iniciarSesion(String username, String password) {
        ingresarUsername(username);
        ingresarPassword(password);
        clickBotonLogin();
    }

    public String obtenerMensajeError() {
        WebDriverWait wait = new WebDriverWait(this.getDriver(), Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeError)).getText();
    }
}
