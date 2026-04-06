package com.foodtech.automation.questions;

import com.foodtech.automation.models.responses.WorkerHealthResponse;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import net.serenitybdd.screenplay.Question;
import java.util.Map;

public final class TheWorkerOutboxDetails {

    private TheWorkerOutboxDetails() {}

    private static Map<String, Object> details(net.serenitybdd.screenplay.Actor actor) {
        WorkerHealthResponse h = actor.recall(ScenarioMemoryKeys.WORKER_HEALTH_RESPONSE);
        WorkerHealthResponse.ComponentHealth outbox = h.getComponents().get("workerOutbox");
        return outbox != null ? outbox.getDetails() : null;
    }

    public static Question<Boolean> containsPendingEvents() {
        return actor -> details(actor) != null && details(actor).containsKey("pendingEvents");
    }

    public static Question<Boolean> containsFailedEvents() {
        return actor -> details(actor) != null && details(actor).containsKey("failedEvents");
    }

    public static Question<Boolean> containsLastProcessedAt() {
        return actor -> details(actor) != null && details(actor).containsKey("lastProcessedAt");
    }
}
