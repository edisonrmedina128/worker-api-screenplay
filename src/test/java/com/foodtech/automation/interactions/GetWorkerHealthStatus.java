package com.foodtech.automation.interactions;

import com.foodtech.automation.utils.ApiRequestExecutor;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;

public class GetWorkerHealthStatus implements Interaction {

    public static GetWorkerHealthStatus check() { return Tasks.instrumented(GetWorkerHealthStatus.class); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Response response = ApiRequestExecutor.get(actor, "/actuator/health", "GET /actuator/health");
        actor.remember(ScenarioMemoryKeys.LAST_RESPONSE, response);
    }
}
