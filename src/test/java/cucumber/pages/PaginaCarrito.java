package cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaginaCarrito extends Pagina {

    private By checkoutButton = By.id("checkout");

    public PaginaCarrito(WebDriver driver) {
        super(driver);
    }

    public void clickCheckout() {
        WebDriverWait wait = new WebDriverWait(this.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }
}
