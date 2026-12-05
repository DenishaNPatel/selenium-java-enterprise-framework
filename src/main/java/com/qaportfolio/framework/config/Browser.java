package com.qaportfolio.framework.config;

public enum Browser {
    CHROME,
    FIREFOX,
    EDGE;

    public static Browser from(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Browser name is empty, use one of: chrome, firefox, edge");
        }
        try {
            return valueOf(value.trim().toUpperCase());
        }catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unsupported browser '"+value+ "'. Use one of: chrome, firefox, edge");
        }
    }
}
