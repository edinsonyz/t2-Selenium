package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

import java.nio.file.Path;
import java.nio.file.Paths;

public class LoginSteps {

    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton   = By.id("loginBtn");
    private final By messageBox    = By.id("mensaje");

    @Given("Se navega a la pagina de Login")
    public void navegarPagina() {
        Path htmlPath = Paths.get("src/test/resources/login_acmebank.html").toAbsolutePath();
        GlobalSteps.driver.get(htmlPath.toUri().toString());
    }

    @When("Se completa el formulario con el username {string} y el password {string}")
    public void completarFormulario(String username, String password) {
        GlobalSteps.driver.findElement(usernameInput).clear();
        GlobalSteps.driver.findElement(usernameInput).sendKeys(username);

        GlobalSteps.driver.findElement(passwordInput).clear();
        GlobalSteps.driver.findElement(passwordInput).sendKeys(password);
    }

    @When("Se hace clic en Login")
    public void clicEnLogin() {
        GlobalSteps.driver.findElement(loginButton).click();
    }

    @Then("Se verifica que el mensaje es {string}")
    public void verificarMensaje(String mensajeEsperado) {
        String mensajeActual = GlobalSteps.driver.findElement(messageBox).getText().trim();
        Assertions.assertEquals(mensajeEsperado, mensajeActual);
    }
}