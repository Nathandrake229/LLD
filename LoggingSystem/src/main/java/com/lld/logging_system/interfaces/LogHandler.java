package com.lld.logging_system.interfaces;

import com.lld.logging_system.beans.LogMessage;
import com.lld.logging_system.enums.LogLevel;

public abstract class LogHandler {
    protected LogHandler nextLogHandler;
    protected LogAppender logAppender;
    protected LogLevel level;

    public LogHandler(LogAppender logAppender, LogLevel level){
        this.logAppender = logAppender;
        this.level = level;
    }

    public void setNextLogHandler(LogHandler nextLogHandler){
        this.nextLogHandler = nextLogHandler;
    }

    public void logMessage(String message, LogLevel level) {
        LogMessage logMessage = new LogMessage(level.name() +" : "+message, "", level, System.currentTimeMillis());
        if(level==this.level){
            if(logAppender!=null)
                logAppender.appendLog(logMessage);
            else{
                write(message);
            }
        }
        else{
            if(nextLogHandler!=null)
                nextLogHandler.logMessage(message, level);
            else
                throw new RuntimeException("Log Level is not defined");
        }
    }

    protected abstract void write(String message);
}
