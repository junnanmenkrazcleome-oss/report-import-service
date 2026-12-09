package com.northstar.reports;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConfigLoaderTest {
    @Test
    void loadsValidYamlConfig() {
        String yaml = "title: Monthly Billing\nmaxRows: 500\ncolumns:\n - id\n - total\n";
        ConfigLoader loader = new ConfigLoader();

        ReportConfig config = loader.load(yaml);

        assertNotNull(config);
        assertEquals("Monthly Billing", config.getTitle());
        assertEquals(500, config.getMaxRows());
    }

    @Test
    void customerNameIsNeverInterpolated() {
        String out = new TemplateRenderer().render("Hello {customer}", "${java:version}");
        assertEquals("Hello ${java:version}", out);
    }


}
