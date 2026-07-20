public class LoggerSingleton {

    // Private static atribut -> menyimpan satu-satunya instance
    private static LoggerSingleton instance;

    // Private constructor -> mencegah pembuatan objek dari luar class
    private LoggerSingleton() {
        System.out.println("Logger Server dinyalakan (hanya sekali)...");
    }

    // Public static getInstance() + synchronized -> aman dari multithreading
    public static synchronized LoggerSingleton getInstance() {
        if (instance == null) {
            instance = new LoggerSingleton();
        }
        return instance;
    }

    public void catat(String event) {
        System.out.println("LOG SERVER: " + event);
    }
}
