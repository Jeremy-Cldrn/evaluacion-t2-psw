package cucumber.stepDefs;

import cucumber.pages.PaginaInventario;
import cucumber.pages.PaginaLogin;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginStepDefs {

    private static final String ALUMNO = "Jeremy Calderon Chavez";
    private static final String CODIGO = "I202500542";

    private PaginaLogin paginaLogin;
    private PaginaInventario paginaInventario;

    @Given("estoy en la pagina de inicio de sesion")
    public void estoyEnLaPaginaDeInicioDeSesion() {
        paginaLogin = new PaginaLogin(Hooks.getDriver());
    }

    @When("ingreso el usuario {string} y la contraseña {string}")
    public void ingresoUsuarioYContrasena(String username, String password) {
        paginaLogin.ingresarUsername(username);
        paginaLogin.ingresarPassword(password);
    }

    @When("dejo vacio el usuario e ingreso la contraseña {string}")
    public void dejoVacioElUsuario(String password) {
        paginaLogin.ingresarPassword(password);
    }

    @And("hago clic en el boton Login")
    public void hagoClicEnElBotonLogin() {
        paginaLogin.clickBotonLogin();
    }

    @Then("deberia ver el listado de productos con el titulo {string}")
    public void deberiaVerElListadoDeProductos(String tituloEsperado) {
        paginaInventario = new PaginaInventario(Hooks.getDriver());
        String titulo = paginaInventario.obtenerTitulo();
        System.out.println("Alumno: " + ALUMNO + " – " + CODIGO + " | Titulo: " + titulo);
        assertEquals(tituloEsperado, titulo);
    }

    @Then("deberia ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensajeEsperado) {
        String mensaje = paginaLogin.obtenerMensajeError();
        System.out.println("Alumno: " + ALUMNO + " – " + CODIGO + " | Mensaje: " + mensaje);
        assertEquals(mensajeEsperado, mensaje);
    }
}
