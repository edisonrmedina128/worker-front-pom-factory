package com.sofka.foodtech.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public final class StorageCleaner {
    private StorageCleaner() {}

    public static void clearBrowserState(WebDriver driver, String url) {
        try {
            driver.get(url);
            ((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        } catch (Exception ignored) {}
    }
}
