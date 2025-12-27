package com.lld.logging_system.beans;

import com.lld.logging_system.enums.LogLevel;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class LogMessage {
    private String message;
    private String namespace;
    private LogLevel logLevel;
    private Long timestamp;

    public LogMessage(String message, String namespace, LogLevel logLevel, Long timestamp) {
        this.message = message;
        this.namespace = namespace;
        this.logLevel = logLevel;
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public LogLevel getLogLevel() {
        return logLevel;
    }

    public void setLogLevel(LogLevel logLevel) {
        this.logLevel = logLevel;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }
}
