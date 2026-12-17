package LoggerSystem.enums;

public enum LogLevel {
    DEBUG(0),
    INFO(1), 
    WARN(2),
    ERROR(3),
    FATAL(4);

    int value;
    private LogLevel(int value){
        this.value = value;
    }

    public int getValue(){
        return this.value;
    }

    public boolean isGreaterThanOrEqual(LogLevel level){
        return this.value >= level.value;
    }
}
