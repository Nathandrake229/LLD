package com.lld.logging_system.impl;

import com.lld.logging_system.enums.LogLevel;
import com.lld.logging_system.interfaces.LogAppender;
import com.lld.logging_system.interfaces.LogHandler;
import org.springframework.stereotype.Service;

public class DebugLogHandler extends LogHandler {
    public DebugLogHandler(LogAppender logAppender, LogLevel level) {
        super(logAppender, level);
    }

    @Override
    protected void write(String message) {
        System.out.println("DEBUG : "+message);
    }
}
