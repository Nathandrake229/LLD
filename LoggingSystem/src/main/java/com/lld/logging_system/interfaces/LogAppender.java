package com.lld.logging_system.interfaces;

import com.lld.logging_system.beans.LogMessage;

public interface LogAppender {
    void appendLog(LogMessage logMessage);
}
