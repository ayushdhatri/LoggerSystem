package LoggerSystem.strategies.appender;

import java.text.Normalizer.Form;

import LoggerSystem.entities.LogMessage;
import LoggerSystem.strategies.formatter.Formatter;

public class ConsoleAppender implements Appender {
    public Formatter formatter;

    public ConsoleAppender(Formatter formatter){
        this.formatter = formatter;
    }

    @Override
    public void append(LogMessage message) {
        //before appending lets format it
        String formatString = formatter.format(message);
       // Appended to console
         System.out.println(formatString);
    }

    @Override
    public Formatter getFormattAppender() {
        return this.formatter;
    }
    
}
