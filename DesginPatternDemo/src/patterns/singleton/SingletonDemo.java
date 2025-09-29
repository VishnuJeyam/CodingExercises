package patterns.singleton;
public class SingletonDemo {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        logger1.log("Application started.");
        logger2.log("User logged in.");
        System.out.println("Are both loggers same? " + (logger1 == logger2));
    }
}