package com.elvis.stepDefinitions;

import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

public class ParameterDefinition {
    @ParameterType(".*")
    public Actor usuario(String usuario) {
        return OnStage.theActorCalled(usuario);
    }
}
