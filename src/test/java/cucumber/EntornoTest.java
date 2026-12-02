package cucumber;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EntornoTest {
    @Test
    void firefoxAbreSauceDemo(){
        WebDriver driver = new FirefoxDriver();         //Selenium Manager descarga lo necesario
        try {
            driver.get("https://www.saucedemo.com/");
            assertEquals("Swag Labs", driver.getTitle());   //Título de la pestaña de Saucedemo
        } finally {
            driver.quit();                              //Cierra Firefox aunque falle
        }
    }
}
