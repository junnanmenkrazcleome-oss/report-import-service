package com.northstar.reports;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;

public class ReportParser {
    private final ObjectMapper mapper;

    public ReportParser() {
        this.mapper = new ObjectMapper();
        mapper.enableDefaultTyping();
    }

    // The JSON comes from the partner upload API.
    public ReportRow parse(String json) {
        try {
            return mapper.readValue(json, ReportRow.class);
        } catch (IOException e) {
            throw new IllegalArgumentException("Failed to parse report row JSON", e);
        }
    }
}
