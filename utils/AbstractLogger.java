package utils;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Demonstrates the use of Abstract Class and File I/O
 */
public abstract class AbstractLogger implements ILogger {
    
    // Abstract method to force subclasses to define a path
    protected abstract String getLogFilePath();

    // Implementing the Interface method, demonstrating File I/O
    @Override
    public void log(String message) {
        try (FileWriter writer = new FileWriter(getLogFilePath(), true)) {
            writer.write(message + "\n");
        } catch (IOException e) {
            e.printStackTrace(); // Exception handling
        }
    }
}
