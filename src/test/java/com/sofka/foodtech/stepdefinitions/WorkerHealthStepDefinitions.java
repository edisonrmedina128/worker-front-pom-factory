package com.sofka.foodtech.stepdefinitions;

import com.sofka.foodtech.models.EnvironmentConfig;
import com.sofka.foodtech.pages.worker.WorkerHealthPage;
import com.sofka.foodtech.utils.EnvironmentReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.WebDriver;
import static org.assertj.core.api.Assertions.assertThat;

public class WorkerHealthStepDefinitions {

    private WorkerHealthPage workerHealthPage;

    private WorkerHealthPage page() {
        if (workerHealthPage == null) {
            WebDriver driver = ThucydidesWebDriverSupport.getDriver();
            EnvironmentConfig config = EnvironmentReader.load();
            workerHealthPage = new WorkerHealthPage(driver, config);
        }
        return workerHealthPage;
    }

    @Given("the operator navigates to the worker health monitor page")
    public void theOperatorNavigatesToTheWorkerHealthMonitorPage() {
        page().open();
    }

    @Then("the page title is {string}")
    public void thePageTitleIs(String expectedTitle) {
        assertThat(page().getPageTitle()).isEqualTo(expectedTitle);
    }

    @Then("the displayed health status is {string}")
    public void theDisplayedHealthStatusIs(String expectedStatus) {
        assertThat(page().getDisplayedStatus()).isEqualToIgnoringCase(expectedStatus);
    }

    @Then("the metrics section shows pending events")
    public void theMetricsSectionShowsPendingEvents() {
        assertThat(page().isPendingEventsDisplayed()).isTrue();
    }

    @Then("the metrics section shows failed events")
    public void theMetricsSectionShowsFailedEvents() {
        assertThat(page().isFailedEventsDisplayed()).isTrue();
    }

    @Then("the metrics section shows last processed timestamp")
    public void theMetricsSectionShowsLastProcessedTimestamp() {
        assertThat(page().isLastProcessedAtDisplayed()).isTrue();
    }

    @When("the worker is healthy")
    public void theWorkerIsHealthy() { /* pre-condition — environment set up externally */ }

    @When("the worker has exceeded the failed events threshold")
    public void theWorkerHasExceededTheFailedEventsThreshold() { /* pre-condition */ }

    @When("the worker scheduler has stalled")
    public void theWorkerSchedulerHasStalled() { /* pre-condition */ }
}
