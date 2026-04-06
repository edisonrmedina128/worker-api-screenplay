package com.foodtech.automation.stepdefinitions;

import com.foodtech.automation.questions.TheWorkerHealthStatus;
import com.foodtech.automation.questions.TheWorkerOutboxDetails;
import com.foodtech.automation.tasks.CheckWorkerHealth;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class WorkerHealthCheckStepDefinitions {

    @Given("the worker service is running")
    public void theWorkerServiceIsRunning() { /* environment assumed running */ }

    @When("the monitor queries the worker health endpoint")
    public void theMonitorQueriesTheWorkerHealthEndpoint() {
        actor().attemptsTo(CheckWorkerHealth.status());
    }

    @Then("the global health status is {string}")
    public void theGlobalHealthStatusIs(String expectedStatus) {
        actor().should(seeThat(TheWorkerHealthStatus.globalStatus(), equalTo(expectedStatus)));
    }

    @Then("the HTTP response code is {int}")
    public void theHttpResponseCodeIs(int expectedCode) {
        actor().should(seeThat(TheWorkerHealthStatus.httpStatusCode(), equalTo(expectedCode)));
    }

    @Then("the workerOutbox component status is {string}")
    public void theWorkerOutboxComponentStatusIs(String expectedStatus) {
        actor().should(seeThat(TheWorkerHealthStatus.outboxComponentStatus(), equalTo(expectedStatus)));
    }

    @Then("the workerOutbox details include pendingEvents, failedEvents and lastProcessedAt")
    public void theWorkerOutboxDetailsIncludeMetrics() {
        actor().should(
            seeThat(TheWorkerOutboxDetails.containsPendingEvents(), is(true)),
            seeThat(TheWorkerOutboxDetails.containsFailedEvents(), is(true)),
            seeThat(TheWorkerOutboxDetails.containsLastProcessedAt(), is(true))
        );
    }

    private net.serenitybdd.screenplay.Actor actor() {
        return OnStage.theActorInTheSpotlight();
    }
}
