@worker-health
Feature: Worker Health Check
  As a platform monitor
  I want to query the worker health endpoint
  So that I can detect when the worker outbox is degraded

  Background:
    Given the worker service is running

  @worker-health-up
  Scenario: Worker reports UP when all components are healthy
    When the monitor queries the worker health endpoint
    Then the HTTP response code is 200
    And the global health status is "UP"
    And the workerOutbox component status is "UP"
    And the workerOutbox details include pendingEvents, failedEvents and lastProcessedAt

  @worker-health-warn
  Scenario: Worker reports WARN when failed events exceed warn threshold
    When the monitor queries the worker health endpoint
    Then the HTTP response code is 200
    And the global health status is "WARN"
    And the workerOutbox component status is "WARN"
    And the workerOutbox details include pendingEvents, failedEvents and lastProcessedAt

  @worker-health-down-failed
  Scenario: Worker reports DOWN when failed events exceed critical threshold
    When the monitor queries the worker health endpoint
    Then the HTTP response code is 503
    And the global health status is "DOWN"
    And the workerOutbox component status is "DOWN"
    And the workerOutbox details include pendingEvents, failedEvents and lastProcessedAt

  @worker-health-down-stall
  Scenario: Worker reports DOWN when scheduler has not run within timeout
    When the monitor queries the worker health endpoint
    Then the HTTP response code is 503
    And the global health status is "DOWN"
    And the workerOutbox component status is "DOWN"
    And the workerOutbox details include pendingEvents, failedEvents and lastProcessedAt

  @worker-health-details
  Scenario: Worker health response always includes outbox details
    When the monitor queries the worker health endpoint
    Then the workerOutbox details include pendingEvents, failedEvents and lastProcessedAt
