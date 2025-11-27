package co.com.screenplay.gorest.api.hook;

import co.com.screenplay.gorest.api.utils.Constants;
import io.cucumber.java.Before;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.thucydides.model.util.EnvironmentVariables;

public class ActorSetup {
    private EnvironmentVariables environmentVariables;

    @Before
    public void prepareStage() {
        OnStage.setTheStage(new OnlineCast());
        String theBaseUrl = EnvironmentSpecificConfiguration.from(environmentVariables)
                .getProperty(Constants.BASE_URL_KEY);
        OnStage.theActorCalled(Constants.ACTOR_NAME)
                .whoCan(CallAnApi.at(theBaseUrl));
    }
}
