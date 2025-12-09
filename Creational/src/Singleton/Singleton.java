package Singleton;

// Ensures only one instance of a class exists in the whole application
// Use When: Logging, DB connection, configuration management, caches
public class Singleton {
    private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
