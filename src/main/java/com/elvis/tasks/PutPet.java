package com.elvis.tasks;

import io.restassured.http.ContentType;
import lombok.AllArgsConstructor;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;

import static net.serenitybdd.screenplay.Tasks.instrumented;

@AllArgsConstructor
public class PutPet implements Task {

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
        return instrumented(PutPet.class, id, categoryId, categoryName, name, photoUrl, tagId, tagName, status);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String body = "{"
                + "\"id\": " + id + ","
                + "\"category\": {"
                + "\"id\": " + categoryId + ","
                + "\"name\": \"" + categoryName + "\""
                + "},"
                + "\"name\": \"" + name + "\","
                + "\"photoUrls\": [\"" + photoUrl + "\"],"
                + "\"tags\": [{"
                + "\"id\": " + tagId + ","
                + "\"name\": \"" + tagName + "\""
                + "}],"
                + "\"status\": \"" + status + "\""
                + "}";

        actor.attemptsTo(
                Put.to("/pet")
                        .with(req -> req.contentType(ContentType.JSON)
                                .accept(ContentType.JSON)
                                .body(body)
                                .log().all())
        );

        SerenityRest.lastResponse().prettyPrint();
    }
}
