package com.reports.loggers;

import com.reports.Logger;

public class DefaultLogger implements Logger {
    @Override       
    public void log(String message) {
        System.out.println("DefaultLogger: " + message);
    }
}
