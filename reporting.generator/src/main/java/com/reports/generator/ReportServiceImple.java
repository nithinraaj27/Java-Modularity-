package com.reports.generator;

import com.reports.ReportService;

public class ReportServiceImple implements ReportService {
    @Override
    public String generateReport() {  
        return "This is a detailed report from the generator module"; 
    }
}
