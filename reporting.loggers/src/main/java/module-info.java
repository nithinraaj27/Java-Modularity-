module reporting.loggers {
    requires reporting.api;
    provides com.reports.Logger with com.reports.loggers.DefaultLogger;
}
