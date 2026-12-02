package cucumber.stepDefs;

import cucumber.pages.PaginaCarrito;
import cucumber.pages.PaginaCheckout;
import cucumber.pages.PaginaConfirmacion;
import cucumber.pages.PaginaInventario;
import cucumber.pages.PaginaLogin;
import cucumber.pages.PaginaResumen;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CompraStepDefs {

    private static final String ALUMNO = "Jeremy Calderon Chavez";
    private static final String CODIGO = "I202500542";

    private PaginaInventario paginaInventario;
    private PaginaResumen paginaResumen;

    @Given("el cliente inicia sesión con el usuario {string} y contraseña {string}")
    public void elClienteIniciaSesion(String username, String password) {
        PaginaLogin paginaLogin = new PaginaLogin(Hooks.getDriver());
        paginaLogin.iniciarSesion(username, password);
        paginaInventario = new PaginaInventario(Hooks.getDriver());
    }

    @When("agrega el producto {string} al carrito")
    public void agregaElProductoAlCarrito(String producto) {
        paginaInventario.agregarProducto(producto);
    }

    @And("procede al checkout ingresando nombre {string}, apellido {string} y código postal {string}")
    public void procedeAlCheckout(String nombre, String apellido, String codigoPostal) {
        paginaInventario.clickCarrito();
        new PaginaCarrito(Hooks.getDriver()).clickCheckout();
        PaginaCheckout paginaCheckout = new PaginaCheckout(Hooks.getDriver());
        paginaCheckout.ingresarDatos(nombre, apellido, codigoPostal);
        paginaCheckout.clickContinuar();
    }

    @And("verifica que el resumen del pedido muestra un total de productos de {string}")
    public void verificaElTotalDeProductos(String totalEsperado) {
        paginaResumen = new PaginaResumen(Hooks.getDriver());
        String itemTotal = paginaResumen.obtenerItemTotal();
        System.out.println("Alumno: " + ALUMNO + " – " + CODIGO + " | " + itemTotal);
        assertEquals(totalEsperado, itemTotal.replace("Item total:", "").trim());
    }

    @And("completa el pedido")
    public void completaElPedido() {
        paginaResumen.clickFinish();
    }

    @Then("debería ver el mensaje de confirmación {string}")
    public void deberiaVerElMensajeDeConfirmacion(String mensajeEsperado) {
        String mensaje = new PaginaConfirmacion(Hooks.getDriver()).obtenerMensajeConfirmacion();
        System.out.println("Alumno: " + ALUMNO + " – " + CODIGO + " | Confirmacion: " + mensaje);
        assertEquals(mensajeEsperado, mensaje);
    }
}
