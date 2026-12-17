package LoggerSystem;

import java.lang.System.Logger.Level;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.LogManager;

import LoggerSystem.entities.LogMessage;
import LoggerSystem.enums.LogLevel;
import LoggerSystem.strategies.appender.Appender;

// per class we initiate this class with package name like org.services.orderService
public class Logger {
    public final String name;
    public final LogLevel minLevel;

    public final List<Appender> appenders;

    public Logger(String name, LogLevel minLevel){
        this.name = name;
        this.minLevel = minLevel;
        this.appenders = new CopyOnWriteArrayList<>();
    }


    public void addAppender(Appender appender){
        this.appenders.add(appender);
    }

    public List<Appender> getAppenders(){
        return this.appenders;
    }

    private void getLogAndAppend(String message, LogLevel level){
        LogMessage log = new LogMessage(message, LocalDateTime.now(), Thread.currentThread().getName(), level, this.name);
        callAppender(log);
    }

    private void callAppender(LogMessage message){
        // here this way we make the call synchrnous, instead what we can do is
        // get the processor and tell it to process it, like we submit to that processor
        // and accordingly processor will process it.

        // for(Appender appender : appenders){
        //     appender.append(message);
        // }
        LoggerManager manager = LoggerManager.getInstance();
        manager.getAsyncLogProcessor().process(message, this.appenders);

    }

    void DEBUG(String message){
        LogLevel level = LogLevel.DEBUG;
        if(level.isGreaterThanOrEqual(this.minLevel)){
            // create one logMessage
            getLogAndAppend(message, level);
        }
    }

    void INFO(String message){
        if(LogLevel.INFO.isGreaterThanOrEqual(this.minLevel)){
            getLogAndAppend(message, LogLevel.INFO);
        }

    }

    
    void WARN(String message, LogLevel level){
        if(LogLevel.WARN.isGreaterThanOrEqual(this.minLevel)){
            getLogAndAppend(message, LogLevel.WARN);
        }
    }    


    void ERROR(String message, LogLevel level){
        if(LogLevel.ERROR.isGreaterThanOrEqual(this.minLevel)){
            getLogAndAppend(message, LogLevel.ERROR);
        }
    }


    void FATAL(String message, LogLevel level){
        if(LogLevel.FATAL.isGreaterThanOrEqual(this.minLevel)){
            getLogAndAppend(message, LogLevel.FATAL);
        }
    }



}
