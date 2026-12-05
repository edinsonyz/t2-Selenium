package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

import java.nio.file.Path;
import java.nio.file.Paths;

public class LoginSteps {

    @Given("Se navega a la pagina de Login")
    public void navegarPagina() {
        GlobalSteps.driver.get("file:///D:/t2/login_acmebank.html");
    }
    @When("Se completa el formulario con el username {string} y el password {string}")
    public void completarFormulario(String username, String password) {
        // escribir el username en el input
        GlobalSteps.driver.findElement(By.id("username")).sendKeys(username);

        // escribir el password en el input
        GlobalSteps.driver.findElement(By.id("password")).sendKeys(password);

        // hacer clic en el botón
        GlobalSteps.driver.findElement(By.id("loginBtn")).click();
    }

    @Then("Se verifica que el mensaje es {string}")
    public void verificarMensaje(String mensajeEsperado) {
        String mensajeActual = GlobalSteps.driver.findElement(By.id("mensaje")).getText();
        Assertions.assertEquals(mensajeEsperado, mensajeActual);
    }

    @Then("Se cierra la sesion del navegador")
    public void cerrarSesionNavegador() {
        if (GlobalSteps.driver != null) {
            GlobalSteps.driver.quit();
            GlobalSteps.driver = null;
        }
    }
}