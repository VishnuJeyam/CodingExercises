package patterns.observer;
import java.util.*;
public class WeatherStation {
    private List<Observer> observers = new ArrayList<>();
    private int temperature;
    public void addObserver(Observer obs) { observers.add(obs); }
    public void removeObserver(Observer obs) { observers.remove(obs); }
    public void setTemperature(int newTemp) {
        System.out.println("\nWeatherStation: New temperature = " + newTemp);
        this.temperature = newTemp;
        notifyObservers();
    }
    private void notifyObservers() {
        for (Observer obs : observers) { obs.update(temperature); }
    }
}