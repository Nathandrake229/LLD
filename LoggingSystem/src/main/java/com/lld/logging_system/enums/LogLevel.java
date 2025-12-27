package com.lld.logging_system.enums;

public enum LogLevel {
    DEBUG(1),
    INFO(2),
    WARN(3);

    private final int value;
    LogLevel(int value){
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
