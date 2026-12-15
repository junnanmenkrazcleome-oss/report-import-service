package com.northstar.reports;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

public class ConfigLoader {
    // Customers upload this YAML to configure their report imports.
    public ReportConfig load(String yamlText) {
        Yaml yaml = new Yaml(new Constructor(ReportConfig.class, new LoaderOptions()));
        return yaml.load(yamlText);
    }
}
