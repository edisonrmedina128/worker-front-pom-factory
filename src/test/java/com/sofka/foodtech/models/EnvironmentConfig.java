package com.sofka.foodtech.models;

public record EnvironmentConfig(
    String appBaseUrl,
    String workerHealthPath,
    int explicitTimeoutSeconds
) {
    public String loginUrl() { return appBaseUrl + "/login"; }
    public String workerHealthUrl() { return appBaseUrl + workerHealthPath; }
}
