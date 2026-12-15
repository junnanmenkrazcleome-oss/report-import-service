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
    void rejectsYamlThatNameAJavaClass() {
        String yaml = "!!java.io/File [\"/tmp/x\"]";
        assertThrows(org.yaml.snakeyaml.error.YAMLException.class, () -> new ConfigLoader().load(yaml));
    }
}
