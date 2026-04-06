@worker-health-ui
Feature: Worker Health Monitor UI
  As a kitchen operator
  I want to view the worker health status on the monitoring page
  So that I can quickly identify when the worker is degraded

  @worker-health-ui-up
  Scenario: Monitoring page displays UP status when worker is healthy
    Given the operator navigates to the worker health monitor page
    And the worker is healthy
    Then the page title is "Worker Health Monitor"
    And the displayed health status is "UP"
    And the metrics section shows pending events
    And the metrics section shows failed events
    And the metrics section shows last processed timestamp

  @worker-health-ui-warn
  Scenario: Monitoring page displays WARN status when failed events exceed threshold
    Given the operator navigates to the worker health monitor page
    And the worker has exceeded the failed events threshold
    Then the displayed health status is "WARN"
    And the metrics section shows pending events
    And the metrics section shows failed events

  @worker-health-ui-down
  Scenario: Monitoring page displays DOWN status when scheduler has stalled
    Given the operator navigates to the worker health monitor page
    And the worker scheduler has stalled
    Then the displayed health status is "DOWN"
    And the metrics section shows pending events
    And the metrics section shows last processed timestamp

  @worker-health-ui-metrics
  Scenario: Monitoring page always shows the outbox metrics section
    Given the operator navigates to the worker health monitor page
    Then the metrics section shows pending events
    And the metrics section shows failed events
    And the metrics section shows last processed timestamp
