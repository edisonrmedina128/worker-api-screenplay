package com.foodtech.automation.questions;

import com.foodtech.automation.models.responses.WorkerHealthResponse;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import net.serenitybdd.screenplay.Question;

public final class TheWorkerHealthStatus {

    private TheWorkerHealthStatus() {}

    public static Question<String> globalStatus() {
        return actor -> actor.<WorkerHealthResponse>recall(ScenarioMemoryKeys.WORKER_HEALTH_RESPONSE).getStatus();
    }

    public static Question<String> outboxComponentStatus() {
        return actor -> {
            WorkerHealthResponse h = actor.recall(ScenarioMemoryKeys.WORKER_HEALTH_RESPONSE);
            WorkerHealthResponse.ComponentHealth outbox = h.getComponents().get("workerOutbox");
            return outbox != null ? outbox.getStatus() : null;
        };
    }

    public static Question<Integer> httpStatusCode() {
        return actor -> actor.<io.restassured.response.Response>recall(ScenarioMemoryKeys.LAST_RESPONSE).statusCode();
    }
}
