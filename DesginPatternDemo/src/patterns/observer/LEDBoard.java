package patterns.observer;
public class LEDBoard implements Observer {
    public void update(int temperature) {
        System.out.println("LEDBoard: Display shows " + temperature + "°C");
    }
}