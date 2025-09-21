package com.elvis.tasks;

import io.restassured.http.ContentType;
import lombok.AllArgsConstructor;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.interactions.Post;

import static net.serenitybdd.screenplay.Tasks.instrumented;

@AllArgsConstructor
public class PostPet implements Task {
    private final int id;
    private final int categoryId;
    private final String categoryName;
    private final String name;
    private final String photoUrl;
    private final int tagId;
    private final String tagName;
    private final String status;

    public static Performable conDatos(int id, int categoryId, String categoryName, String name,
                                       String photoUrl, int tagId, String tagName, String status) {
        return instrumented(PostPet.class, id, categoryId, categoryName, name, photoUrl, tagId, tagName, status);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String body = "{"
                + "\"id\": " + id + ","
                + "\"category\": {"
                + "\"id\": " + categoryId + ","
                + "\"name\": " + categoryName   // sin comillas aquí
                + "},"
                + "\"name\": " + name + ","     // sin comillas aquí
                + "\"photoUrls\": [" + photoUrl + "]," // igual
                + "\"tags\": [{"
                + "\"id\": " + tagId + ","
                + "\"name\": " + tagName
                + "}],"
                + "\"status\": " + status
                + "}";

        actor.attemptsTo(
                Post.to("/pet")
                        .with(requestSpecification -> requestSpecification
                                .contentType(ContentType.JSON)
                                .header("Accept", "application/json")
                                .body(body)
                                .log().all()
                        )
        );

        SerenityRest.lastResponse().prettyPrint();

        if (SerenityRest.lastResponse().statusCode() == 200) {
            OnStage.theActorInTheSpotlight().remember("id", id);
            String petId = actor.recall("id").toString();
            System.out.println("PET ID: " + petId);
        }
    }
}
