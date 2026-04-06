package com.sofka.foodtech.pages.worker;

import com.sofka.foodtech.models.EnvironmentConfig;
import com.sofka.foodtech.pages.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WorkerHealthPage extends BasePage {

    @FindBy(css = "[data-testid='health-status-badge']")
    private WebElement statusBadge;

    @FindBy(css = "[data-testid='worker-health-title']")
    private WebElement pageTitle;

    @FindBy(css = "[data-testid='pending-events-value']")
    private WebElement pendingEventsValue;

    @FindBy(css = "[data-testid='failed-events-value']")
    private WebElement failedEventsValue;

    @FindBy(css = "[data-testid='last-processed-at-value']")
    private WebElement lastProcessedAtValue;

    public WorkerHealthPage(WebDriver driver, EnvironmentConfig environmentConfig) {
        super(driver, environmentConfig);
    }

    public void open() {
        openRelativePath(environmentConfig.workerHealthPath());
    }

    public String getDisplayedStatus() {
        return waits.waitForVisible(By.cssSelector("[data-testid='health-status-badge']")).getText().trim();
    }

    public String getPageTitle() {
        return waits.waitForVisible(By.cssSelector("[data-testid='worker-health-title']")).getText().trim();
    }

    public boolean isPendingEventsDisplayed() {
        try {
            return waits.waitForVisible(By.cssSelector("[data-testid='pending-events-value']")).isDisplayed();
        } catch (Exception e) { return false; }
    }

    public boolean isFailedEventsDisplayed() {
        try {
            return waits.waitForVisible(By.cssSelector("[data-testid='failed-events-value']")).isDisplayed();
        } catch (Exception e) { return false; }
    }

    public boolean isLastProcessedAtDisplayed() {
        try {
            return waits.waitForVisible(By.cssSelector("[data-testid='last-processed-at-value']")).isDisplayed();
        } catch (Exception e) { return false; }
    }

    public String getStatusBadgeCssClass() {
        try {
            WebElement badge = waits.waitForVisible(By.cssSelector("[data-testid='health-status-badge']"));
            return badge.getAttribute("class");
        } catch (Exception e) { return ""; }
    }
}
