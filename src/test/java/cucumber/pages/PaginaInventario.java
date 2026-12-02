package cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaginaInventario extends Pagina {

    private By titulo = By.className("title");
    private By listaProductos = By.className("inventory_list");
    private By iconoCarrito = By.className("shopping_cart_link");

    public PaginaInventario(WebDriver driver) {
        super(driver);
    }

    private WebDriverWait esperar() {
        return new WebDriverWait(this.getDriver(), Duration.ofSeconds(10));
    }

    public String obtenerTitulo() {
        return esperar().until(ExpectedConditions.visibilityOfElementLocated(titulo)).getText();
    }

    public void agregarProducto(String nombreProducto) {
        esperar().until(ExpectedConditions.visibilityOfElementLocated(listaProductos));
        By botonAgregar = By.xpath("//div[@class='inventory_item']"
                + "[.//div[@data-test='inventory-item-name' and normalize-space()='" + nombreProducto + "']]"
                + "//button");
        esperar().until(ExpectedConditions.elementToBeClickable(botonAgregar)).click();
    }

    public void clickCarrito() {
        this.getDriver().findElement(iconoCarrito).click();
    }
}
