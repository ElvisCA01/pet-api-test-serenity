package com.elvis.stepDefinitions;

import com.elvis.questions.ResponseCode;
import com.elvis.tasks.GetPetsByStatus;
import com.elvis.tasks.PostPet;
import com.elvis.tasks.PutPet;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

import static org.assertj.core.api.Java6Assertions.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class PetStepDefinitions {

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }


    @Given("el {usuario} tiene el endpoint de la PetStore")
    public void elUsuarioTieneElEndpointDeLaPetStore(Actor usuario) {
        usuario.whoCan(CallAnApi.at("https://petstore.swagger.io/v2"));
    }

    @When("el usuario realiza una consulta de las mascotas con estado {string}")
    public void elUsuarioRealizaUnaConsultaDeLasMascotasConEstado(String status) {
        Actor usuario = OnStage.theActorInTheSpotlight();
        usuario.attemptsTo(GetPetsByStatus.fromEndpoint("/pet/findByStatus", status));
    }

    @Then("el codigo de respuesta deberia ser {int}")
    public void elCodigoDeRespuestaDeberiaSer(int responseCode) {
        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat("El codigo de respuesta es", ResponseCode.getStatus(), equalTo(responseCode))
        );
    }


    @When("^el usuario crea una mascota con id (.*), categoria (.*), nombreCategoria (.*), nombre (.*), foto (.*), tagId (.*), tagName (.*), estado (.*)$")
    public void elUsuarioCreaUnaMascota(int id, int categoryId, String categoryName, String name,
                                        String photoUrl, int tagId, String tagName, String status) {
        Actor usuario = OnStage.theActorInTheSpotlight();
        usuario.attemptsTo(
                PostPet.conDatos(id, categoryId, categoryName, name, photoUrl, tagId, tagName, status)
        );
    }

    @When("el usuario actualiza una mascota con id {int}, categoria {int}, nombreCategoria {string}, nombre {string}, foto {string}, tagId {int}, tagName {string}, estado {string}")
    public void elUsuarioActualizaUnaMascota(
            int id,
            int categoryId,
            String categoryName,
            String name,
            String photoUrl,
            int tagId,
            String tagName,
            String status) {

        Actor usuario = OnStage.theActorInTheSpotlight();
        usuario.attemptsTo(
                PutPet.conDatos(id, categoryId, categoryName, name, photoUrl, tagId, tagName, status)
        );
    }


    @Then("la respuesta deberia contener el nombre {string}")
    public void laRespuestaDeberiaContenerElNombre(String expectedName) {
        String actualName = SerenityRest.lastResponse().jsonPath().getString("name");
        assertThat(actualName).isEqualTo(expectedName);
    }

    @Then("el estado deberia ser {string}")
    public void elEstadoDeberiaSer(String expectedStatus) {
        String actualStatus = SerenityRest.lastResponse().jsonPath().getString("status");
        assertThat(actualStatus).isEqualTo(expectedStatus);
    }

}
