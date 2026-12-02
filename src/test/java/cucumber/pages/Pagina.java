package cucumber.pages;

import org.openqa.selenium.WebDriver;

public class Pagina {       //Molde para las páginas (Page Object)
    private final WebDriver driver;

    public Pagina(WebDriver driver){    //Cada página recibe el navegador
        this.driver = driver;
    }

    public WebDriver getDriver(){
        return driver;
    }
}
