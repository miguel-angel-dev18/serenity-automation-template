package com.automation.template.stepdefinitions;

import com.automation.template.tasks.OpenThePage;
import io.cucumber.java.en.Given;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;

public class OpenPageStep {

    @Given("el usuario ingresa a la plataforma")
    public void accessThePlatform()
    {
        // El actor abre la URL
        theActorCalled("Client").wasAbleTo(
                OpenThePage.orangeHrmPlatform()
        );
    }
}
