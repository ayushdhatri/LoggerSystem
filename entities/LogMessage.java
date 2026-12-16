package LoggerSystem.entities;

import java.time.LocalDateTime;

import LoggerSystem.enums.LogLevel;


// here we can use builder pattern to build the object
public class LogMessage {
    public final String message;
    public final LocalDateTime createdAt;
    public final String threadName;
    public final LogLevel level;
    public final String loggerName;

    public LogMessage(String message, LocalDateTime createdAt, String threadName, LogLevel level, String loggerName){
        this.message = message;
        this.createdAt = createdAt;
        this.threadName = threadName;
        this.level = level;
        this.loggerName = loggerName;
    }


    
}
