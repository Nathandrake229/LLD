package com.lld.logging_system.impl;

import com.lld.logging_system.beans.LogMessage;
import com.lld.logging_system.interfaces.LogAppender;
import org.springframework.stereotype.Service;


public class ConsoleLogAppender implements LogAppender {
    @Override
    public void appendLog(LogMessage logMessage) {
        System.out.println(logMessage.getMessage());
    }
}
