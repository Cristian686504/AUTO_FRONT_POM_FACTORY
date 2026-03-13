package com.ticketsystem.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class WebDriverHooks {

    private static final Logger logger = LoggerFactory.getLogger(WebDriverHooks.class);

    @Before(order = 0)
    public void setUp(Scenario scenario) {
        logger.info("========================================");
        logger.info("Iniciando escenario: {}", scenario.getName());
        logger.info("Tags: {}", scenario.getSourceTagNames());
        logger.info("========================================");
    }

    @After(order = 0)
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            logger.error("Escenario FALLIDO: {}", scenario.getName());
        } else {
            logger.info("Escenario EXITOSO: {}", scenario.getName());
        }
    }
}
