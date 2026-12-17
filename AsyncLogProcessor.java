package LoggerSystem;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import LoggerSystem.entities.LogMessage;
import LoggerSystem.strategies.appender.Appender;

public class AsyncLogProcessor {
    // this will run on background thread
    private ExecutorService executorService;

    public AsyncLogProcessor(){
        this.executorService = Executors.newSingleThreadExecutor(runnable ->{
            Thread thread = new Thread(runnable, "AsyncLogProcessor");
            thread.setDaemon(true);
            return  thread;
        });
    }
    
    public void process(LogMessage message, List<Appender> appenders){
        executorService.submit(()->{
            for(Appender appender: appenders){
                appender.append(message);
            }
        });
    }
    
}
