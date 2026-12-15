package com.northstar.reports;

import org.apache.commons.text.StringSubstitutor;

public class TemplateRenderer {
    // Templates may use ${date:yyyy-MM-dd} and other interpolator expressions.
    public String render(String template, String customerName) {
        return StringSubstitutor.createInterpolator()
                .replace(template).replace("{customer}", customerName);
    }
}
