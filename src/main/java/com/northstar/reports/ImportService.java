package com.northstar.reports;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ImportService {
    private static final Logger log = LogManager.getLogger(ImportService.class);

    public ReportRow importReport(String user, String json) {
        log.info("Import requested by " + user);
        return new ReportParser().parse(json);
    }
}
