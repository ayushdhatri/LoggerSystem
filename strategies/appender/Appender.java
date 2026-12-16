package LoggerSystem.strategies.appender;

import LoggerSystem.entities.LogMessage;
import LoggerSystem.strategies.formatter.Formatter;

public interface Appender {
    void append(LogMessage message);
    
    Formatter getFormattAppender();

}
