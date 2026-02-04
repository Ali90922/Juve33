// ================================
// File: main/java/com/fanfit/business/League.java
// ================================
package com.fanfit.business;

public enum League {
    NHL("NHL"),
    NBA("NBA"),
    NFL("NFL"),
    MLB("MLB"),
    EPL("EPL"),
    UCL("UCL"),
    SERIE_A("Serie A");

    private final String displayName;

    League(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }
}
