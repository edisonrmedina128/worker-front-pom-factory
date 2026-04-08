package com.sofka.foodtech.utils;

import com.sofka.foodtech.models.EnvironmentConfig;

public final class EnvironmentReader {
    private EnvironmentReader() {}

    public static EnvironmentConfig load() {
        String appBaseUrl = System.getProperty("app.base.url", "http://localhost:8081");
        String workerHealthPath = System.getProperty("app.worker.health.path", "/worker-health.html");
        int timeout = 15;
        return new EnvironmentConfig(appBaseUrl, workerHealthPath, timeout);
    }
}
