package LoggerSystem;

import LoggerSystem.enums.LogLevel;
import LoggerSystem.strategies.appender.ConsoleAppender;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        LoggerManager logger1 = LoggerManager.getInstance();
        Logger orderServiceLogger = logger1.getLogger("com.service.orderService", LogLevel.INFO);
        
        orderServiceLogger.addAppender(new ConsoleAppender());

        orderServiceLogger.INFO("order service completed");
        logger1.getAsyncLogProcessor().shutdown();
    }
}
