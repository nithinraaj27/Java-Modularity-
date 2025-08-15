package com.app;

import com.reports.ReportService;
import com.reports.Logger;
import java.util.ServiceLoader;

public class Main {
    public static void main(String[] args) {
        ReportService reportService = ServiceLoader.load(ReportService.class).findFirst().orElseThrow(() -> new RuntimeException("ReportService not found"));
        Logger logger = ServiceLoader.load(Logger.class).findFirst().orElseThrow(() -> new RuntimeException("Logger not found"));
        
        String report = reportService.generateReport();
        logger.log("Generated Report: "+ report);
    }
}
