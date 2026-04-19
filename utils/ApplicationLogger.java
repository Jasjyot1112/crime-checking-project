package utils;

/**
 * Concrete implementation of the Abstract Class
 */
public class ApplicationLogger extends AbstractLogger {
    
    @Override
    protected String getLogFilePath() {
        return "system_logs.txt";
    }
}
