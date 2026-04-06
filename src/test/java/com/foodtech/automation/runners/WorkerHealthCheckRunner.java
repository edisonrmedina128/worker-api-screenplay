package com.foodtech.automation.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features/worker/worker-health-check.feature",
    glue = "com.foodtech.automation",
    snippets = CucumberOptions.SnippetType.CAMELCASE,
    tags = "@worker-health"
)
public class WorkerHealthCheckRunner {}
