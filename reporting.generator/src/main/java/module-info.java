module reporting.generator {
    requires reporting.api;
    provides com.reports.ReportService with com.reports.generator.ReportServiceImple;
}
