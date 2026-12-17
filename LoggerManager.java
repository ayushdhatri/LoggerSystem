package LoggerSystem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import LoggerSystem.entities.LogMessage;
import LoggerSystem.enums.LogLevel;


public class LoggerManager {

    private static volatile LoggerManager INSTANCE;

    static Object lock = new Object();


    Map<String, Logger> loggers;

    private AsyncLogProcessor processor;

    public static LoggerManager getInstance(){
        if(INSTANCE == null){
            synchronized(lock){
                if(INSTANCE == null)
                    INSTANCE = new LoggerManager();
            }
        }
        return INSTANCE;
    }

    private LoggerManager(){
        this.loggers = new ConcurrentHashMap<>();
        this.processor = new AsyncLogProcessor();
    }

    Logger getLogger(String name, LogLevel level){
        if(loggers.containsKey(name)){
            return loggers.get(name);
        }
        Logger logger = new Logger(name, level);
        this.loggers.put(name, logger);
        return logger;
    }

    public AsyncLogProcessor getAsyncLogProcessor(){
        return this.processor;
    }






}
