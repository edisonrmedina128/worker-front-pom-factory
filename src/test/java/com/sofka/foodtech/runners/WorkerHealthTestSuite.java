package com.sofka.foodtech.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features/worker/worker_health_status.feature",
    glue = "com.sofka.foodtech",
    plugin = {"pretty"},
    tags = "@worker-health-ui"
)
public class WorkerHealthTestSuite {}
