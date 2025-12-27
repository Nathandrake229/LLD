package com.lld.logging_system;

import com.lld.logging_system.enums.LogLevel;
import com.lld.logging_system.impl.ConsoleLogAppender;
import com.lld.logging_system.impl.FileLogAppender;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@SpringBootApplication
public class LoggingSystem {

	public static void main(String[] args) {
		SpringApplication.run(LoggingSystem.class, args);
        ConsoleLogAppender logAppender = new ConsoleLogAppender();
        FileLogAppender fileLogAppender = new FileLogAppender("/Users/namantyagi/study/log.txt");
        Logger logger = Logger.getInstance(fileLogAppender);

        logger.log("THIS IS TEST", LogLevel.INFO);
	}

}
