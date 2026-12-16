package LoggerSystem.strategies.formatter;

import LoggerSystem.entities.LogMessage;

public class JsonFormatter implements Formatter {

    @Override
    public String format(LogMessage message) {
        return """
            {
                "timestamp" : "%s",
                "level" : "%s",
                "thread" : "%s",
                "message" : "%s",
                "loggerName: "%s"
            }""".formatted(message.createdAt,message.level, message.threadName, message.message, message.loggerName);

    }
    
    

}
