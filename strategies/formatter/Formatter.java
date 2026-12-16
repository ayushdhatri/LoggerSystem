package LoggerSystem.strategies.formatter;

import LoggerSystem.entities.LogMessage;

public interface Formatter {
    String format(LogMessage message);
}
