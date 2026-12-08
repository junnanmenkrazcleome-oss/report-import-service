package com.northstar.reports;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ReportParserTest {
    @Test
    void parsesReportRowJson() {
        ReportParser parser = new ReportParser();

        ReportRow row = parser.parse("{\"customer\":\"Acme\",\"amount\":12.50}");

        assertNotNull(row);
        assertEquals("Acme", row.getCustomer());
        assertEquals(new BigDecimal("12.50"), row.getAmount());
    }
}
