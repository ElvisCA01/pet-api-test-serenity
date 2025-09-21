package com.elvis.tasks;

import io.restassured.http.ContentType;
import lombok.AllArgsConstructor;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static net.serenitybdd.screenplay.Tasks.instrumented;

@AllArgsConstructor
public class GetPetsByStatus implements Task {
    private final String endpoint;
    private final String status;

    public static Performable fromEndpoint(String endpoint, String status) {
        return instrumented(GetPetsByStatus.class, endpoint, status);
    }

    @Override
    public <T extends Actor> void performAs(T usuario) {
        System.out.println("Ejecutando GetPetsByStatus...");
        usuario.attemptsTo(
                Get.resource(endpoint).with(requestSpecification -> requestSpecification
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .param("status", status)
                        .log().all()));
    }
}
