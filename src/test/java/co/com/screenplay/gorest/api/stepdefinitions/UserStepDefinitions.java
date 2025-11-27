package co.com.screenplay.gorest.api.stepdefinitions;

import co.com.screenplay.gorest.api.questions.ResponseCode;
import co.com.screenplay.gorest.api.questions.ResponseBody;
import co.com.screenplay.gorest.api.tasks.CreateUser;
import co.com.screenplay.gorest.api.utils.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.module.jsv.JsonSchemaValidator;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;

public class UserStepDefinitions {

    // NOTA: No necesitamos @Before ni EnvironmentVariables aquí.
    // Esa responsabilidad se movió a la clase 'ActorSetup' en el paquete 'hook'.

    @Given("que {string} tiene credenciales validas para acceder a la API de GoRest")
    public void queTieneCredencialesValidas(String actorName) {
        // El Hook 'ActorSetup' ya configuró al actor y le dio la habilidad CallAnApi.
        // Aquí simplemente aseguramos que el actor esté en el foco (Spotlight).
        theActorCalled(actorName);
    }

    @When("el actor intenta crear un nuevo usuario con datos aleatorios")
    public void elActorIntentaCrearUnNuevoUsuarioConDatosAleatorios() {
        theActorInTheSpotlight().attemptsTo(CreateUser.withRandomData());
    }

    @Then("el actor deberia ver que el codigo de respuesta es {int}")
    public void elActorDeberiaVerQueElCodigoDeRespuestaEs(Integer statusCode) {
        theActorInTheSpotlight().should(
                seeThat("El código de respuesta", ResponseCode.was(), equalTo(statusCode))
        );
    }

    @Then("la respuesta deberia cumplir con el esquema de exito de usuarios")
    public void laRespuestaDeberiaCumplirConElEsquema() {
        theActorInTheSpotlight().should(
                seeThat("El body cumple con el esquema",
                        act -> net.serenitybdd.rest.SerenityRest.lastResponse().getBody().asString(),
                        JsonSchemaValidator.matchesJsonSchemaInClasspath("co/com/screenplay/gorest/api/schemas/users-success-schema.json"))
        );
    }

    @Then("la respuesta deberia contener el ID generado y el email registrado")
    public void laRespuestaDeberiaContenerDatos() {
        // Usamos la constante para recuperar el email de la memoria del actor
        String expectedEmail = theActorInTheSpotlight().recall(Constants.REMEMBER_EMAIL_KEY);

        theActorInTheSpotlight().should(
                seeThat("El email retornado", ResponseBody.value("email"), equalTo(expectedEmail))
        );
    }
}