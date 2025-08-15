module myapp {
    requires reporting.api;
    requires reporting.generator;
    requires reporting.loggers;
    
    uses com.reports.ReportService;
    uses com.reports.Logger;
}
