package com.lld.logging_system;

import com.lld.logging_system.enums.LogLevel;
import com.lld.logging_system.impl.DebugLogHandler;
import com.lld.logging_system.impl.InfoLogHandler;
import com.lld.logging_system.impl.WarnLogHandler;
import com.lld.logging_system.interfaces.LogAppender;
import com.lld.logging_system.interfaces.LogHandler;
import org.springframework.stereotype.Service;

public class Logger {

    private final LogHandler logHandler;

    private static Logger instance;

    private Logger(LogAppender logAppender){

        InfoLogHandler infoLogHandler = new InfoLogHandler(logAppender, LogLevel.INFO);
        DebugLogHandler debugLogHandler = new DebugLogHandler(logAppender, LogLevel.DEBUG);
        WarnLogHandler warnLogHandler = new WarnLogHandler(logAppender, LogLevel.WARN);

        infoLogHandler.setNextLogHandler(debugLogHandler);
        debugLogHandler.setNextLogHandler(warnLogHandler);

        this.logHandler = infoLogHandler;
    }

    public static Logger getInstance(LogAppender logAppender){
        if(instance==null){
            instance = new Logger(logAppender);
        }
        return instance;
    }

    void log(String message, LogLevel level){
        logHandler.logMessage(message, level);
    }
}
