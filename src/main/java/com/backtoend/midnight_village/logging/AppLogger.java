package com.backtoend.midnight_village.logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AppLogger {
    private final Logger logger;

    private AppLogger(Class<?> owner) {
        this.logger = LogManager.getLogger(owner);
    }

    public static AppLogger getLogger(Class<?> owner) {
        return new AppLogger(owner);
    }

    public void info(String msg, String sourceMethod, String sourceClass) {

    }
}
