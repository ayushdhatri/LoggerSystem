package LoggerSystem;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import LoggerSystem.entities.LogMessage;
import LoggerSystem.strategies.appender.Appender;


public class AsyncLogProcessor {
    // this will run on background thread
    private ExecutorService executorService;
    String text = "avc";

    public AsyncLogProcessor(){
        this.executorService = Executors.newSingleThreadExecutor(runnable ->{
            Thread thread = new Thread(runnable, "AsyncLogProcessor1");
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

    public void shutdown() throws InterruptedException {
       executorService.shutdown();//# Disable the new task from being submitte
       try{
            if(executorService.awaitTermination(2, TimeUnit.SECONDS)){
                System.err.println("Logger execturo did not terminate in the specified time");
                executorService.shutdownNow();
            }
       }
       catch(InterruptedException e){
         executorService.shutdownNow();
         Thread.currentThread().interrupt();
       }

    }
    
}
