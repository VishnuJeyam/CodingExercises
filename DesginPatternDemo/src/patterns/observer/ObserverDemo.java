package patterns.observer;
public class ObserverDemo {
    public static void main(String[] args) {
        WeatherStation ws = new WeatherStation();
        ws.addObserver(new MobileApp());
        ws.addObserver(new LEDBoard());
        ws.setTemperature(25);
        ws.setTemperature(30);
    }
}