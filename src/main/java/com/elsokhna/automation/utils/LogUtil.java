package com.elsokhna.automation.utils;

import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogUtil {

    // يحدد اسم الكلاس اللي نادى الميثود أوتوماتيك من الـ Call Stack
    private static Logger getLogger() {
        String callerClassName = Thread.currentThread().getStackTrace()[3].getClassName();
        return LogManager.getLogger(callerClassName);
    }

    public static void info(String message, Object... params) {
        getLogger().info(message, params);
        Allure.step(formatMessage(message, params)); // يظهر جوه تقرير Allure كمان!
    }

    public static void debug(String message, Object... params) {
        getLogger().debug(message, params);
    }

    public static void warn(String message, Object... params) {
        getLogger().warn(message, params);
    }

    public static void error(String message, Throwable throwable) {
        getLogger().error(message, throwable);
    }

    private static String formatMessage(String message, Object... params) {
        for (Object param : params) {
            message = message.replaceFirst("\\{\\}", String.valueOf(param));
        }
        return message;
    }
}