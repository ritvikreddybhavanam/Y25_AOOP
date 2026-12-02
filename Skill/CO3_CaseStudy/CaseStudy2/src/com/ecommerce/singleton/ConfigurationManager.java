package com.ecommerce.singleton;

public class ConfigurationManager {

    private static final ConfigurationManager instance =
            new ConfigurationManager();

    private ConfigurationManager() {
        System.out.println("Configuration Manager Initialized");
    }

    public static ConfigurationManager getInstance() {
        return instance;
    }

    public void showConfiguration() {
        System.out.println("E-Commerce Configuration Loaded");
    }
}