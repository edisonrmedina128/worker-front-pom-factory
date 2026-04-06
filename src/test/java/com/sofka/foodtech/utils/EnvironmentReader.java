package com.sofka.foodtech.utils;

import com.sofka.foodtech.models.EnvironmentConfig;

public final class EnvironmentReader {
    private EnvironmentReader() {}

    public static EnvironmentConfig load() {
        String appBaseUrl = System.getProperty("app.base.url", "http://localhost:5173");
        String workerHealthPath = "/worker-health";
        int timeout = 15;
        return new EnvironmentConfig(appBaseUrl, workerHealthPath, timeout);
    }
}
