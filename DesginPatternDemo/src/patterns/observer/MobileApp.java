package patterns.observer;
public class MobileApp implements Observer {
    public void update(int temperature) {
        System.out.println("MobileApp: Temperature updated to " + temperature + "°C");
    }
}