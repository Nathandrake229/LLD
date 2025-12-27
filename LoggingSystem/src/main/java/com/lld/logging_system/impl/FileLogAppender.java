package com.lld.logging_system.impl;

import com.lld.logging_system.beans.LogMessage;
import com.lld.logging_system.interfaces.LogAppender;

import java.io.FileWriter;
import java.io.IOException;

public class FileLogAppender implements LogAppender {
    private final String writePath;

    public FileLogAppender(String writePath) {
        this.writePath = writePath;
    }

    @Override
    public void appendLog(LogMessage logMessage) {
        try (FileWriter writer = new FileWriter(writePath, true)) {
            writer.write(logMessage.getMessage() + "\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
