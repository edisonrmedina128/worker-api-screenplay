package com.foodtech.automation.tasks;

import com.foodtech.automation.interactions.GetWorkerHealthStatus;
import com.foodtech.automation.models.responses.WorkerHealthResponse;
import com.foodtech.automation.utils.JsonSupport;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class CheckWorkerHealth implements Task {

    public static CheckWorkerHealth status() { return Tasks.instrumented(CheckWorkerHealth.class); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(GetWorkerHealthStatus.check());
        Response response = actor.recall(ScenarioMemoryKeys.LAST_RESPONSE);
        WorkerHealthResponse health = JsonSupport.readBody(response, WorkerHealthResponse.class);
        actor.remember(ScenarioMemoryKeys.WORKER_HEALTH_RESPONSE, health);
    }
}
