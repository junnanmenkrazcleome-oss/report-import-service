package com.northstar.reports;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;

public class ExportWriter {
    private final YAMLMapper yamlMapper = new YAMLMapper();

    public String toYaml(ReportConfig config) {
        try {
            return yamlMapper.writeValueAsString(config);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to export report config to YAML", e);
        }
    }
}
