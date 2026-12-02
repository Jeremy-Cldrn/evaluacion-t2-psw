package cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaginaResumen extends Pagina {

    private By itemTotal = By.cssSelector("[data-test=\"subtotal-label\"]");
    private By finishButton = By.id("finish");

    public PaginaResumen(WebDriver driver) {
        super(driver);
    }

    public String obtenerItemTotal() {
        WebDriverWait wait = new WebDriverWait(this.getDriver(), Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(itemTotal)).getText();
    }

    public void clickFinish() {
        this.getDriver().findElement(finishButton).click();
    }
}
