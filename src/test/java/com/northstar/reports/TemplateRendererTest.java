package com.northstar.reports;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemplateRendererTest {
    @Test
    void rendersCustomerPlaceholder() {
        TemplateRenderer renderer = new TemplateRenderer();

        String rendered = renderer.render("Hello {customer}", "Acme");

        assertEquals("Hello Acme", rendered);
    }
}
