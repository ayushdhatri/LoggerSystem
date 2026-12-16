package LoggerSystem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import LoggerSystem.enums.LogLevel;


public class LoggerManager {

    Map<String, Logger> loggers;

    public LoggerManager(){
        this.loggers = new ConcurrentHashMap<>();
    }

    Logger getLogger(String name, LogLevel level){
        Logger logger = new Logger(name, level);
        this.loggers.put(name, logger);
        return logger;
    }



    
}
