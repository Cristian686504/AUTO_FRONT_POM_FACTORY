package com.ticketsystem.runners;

import org.junit.platform.suite.api.*;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, net.serenitybdd.cucumber.core.plugin.SerenityReporterParallel")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.ticketsystem.stepdefinitions,com.ticketsystem.hooks")
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@ticket")
public class TestRunner {
}
