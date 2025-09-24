package edu.ccrm.config;

// This class demonstrates the Singleton design pattern.
public class AppConfig {

    // 1. The single, private, static instance of the class.
    private static AppConfig instance;

    private final String dataFolderPath;

    // 2. A private constructor to prevent anyone else from creating an instance.
    private AppConfig() {
        // Default configuration values
        this.dataFolderPath = "data";
    }

    // 3. The public, static method to get the single instance of the class.
    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    // --- Getter for a configuration property ---
    public String getDataFolderPath() {
        return dataFolderPath;
    }
}