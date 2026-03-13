package com.ticketsystem.stepdefinitions;

import com.ticketsystem.pages.CreateTicketPage;
import com.ticketsystem.pages.LoginPage;
import com.ticketsystem.pages.TicketListPage;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.core.Serenity;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.*;

public class CrearTicketSteps {


    private LoginPage loginPage;
    private CreateTicketPage createTicketPage;
    private TicketListPage ticketListPage;

    @Before(order = 1)
    public void setUp() {
        WebDriver driver = Serenity.getDriver();
        loginPage = new LoginPage(driver);
        createTicketPage = new CreateTicketPage(driver);
        ticketListPage = new TicketListPage(driver);
    }

    @Given("que el usuario navega a la pagina de login")
    public void queElUsuarioNavegaALaPaginaDeLogin() {
        loginPage.navigateToLogin();
    }

    @When("el usuario inicia sesion con correo {string} y contrasena {string}")
    public void elUsuarioIniciaSesionConCorreoYContrasena(String email, String password) {
        loginPage.login(email, password);
    }

    @When("el usuario navega al formulario de creacion de ticket")
    public void elUsuarioNavegaAlFormularioDeCreacionDeTicket() {
        ticketListPage.clickCreateTicket();
    }

    @When("el usuario completa el titulo con {string}")
    public void elUsuarioCompletaElTituloCon(String titulo) {
        createTicketPage.enterTitle(titulo);
    }

    @When("el usuario completa la descripcion con {string}")
    public void elUsuarioCompletaLaDescripcionCon(String descripcion) {
        createTicketPage.enterDescription(descripcion);
    }

    @When("el usuario envia el formulario de ticket")
    public void elUsuarioEnviaElFormularioDeTicket() {
        createTicketPage.clickSubmit();
    }


    @Then("el usuario es redirigido a la lista de tickets")
    @Then("el sistema redirige a la lista de tickets")
    public void verificarRedirectAListaDeTickets() {
        assertTrue("No se redirigió a la lista de tickets",
                ticketListPage.isOnTicketListPage());
    }

    @Then("el ticket {string} se muestra en la lista de tickets")
    public void elTicketSeMuestraEnLaListaDeTickets(String ticketTitle) {
        assertTrue("El ticket '" + ticketTitle + "' no se encontro en la lista de tickets",
                ticketListPage.isTicketDisplayed(ticketTitle));
    }

}
