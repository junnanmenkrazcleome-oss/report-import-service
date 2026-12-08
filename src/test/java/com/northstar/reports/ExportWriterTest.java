package com.northstar.reports;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExportWriterTest {
    @Test
    void exportsConfigContainingTitle() {
        ReportConfig config = new ReportConfig();
        config.setTitle("Quarterly Summary");
        config.setMaxRows(100);
        config.setColumns(List.of("customer", "amount"));

        ExportWriter writer = new ExportWriter();
        String yaml = writer.toYaml(config);

        assertTrue(yaml.contains("Quarterly Summary"));
    }
}
