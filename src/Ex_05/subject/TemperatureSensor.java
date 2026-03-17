package Ex_05.subject;

import Ex_05.observer.Observer;
import java.util.*;

public class TemperatureSensor {

    private List<Observer> observers = new ArrayList<>();
    private int temperature;

    public void attach(Observer o) {
        observers.add(o);
    }

    public void notifyObservers() {

        for (Observer o : observers) {
            o.update(temperature);
        }

    }

    public void setTemperature(int temp) {

        temperature = temp;

        System.out.println("\nCảm biến: Nhiệt độ = " + temp);

        notifyObservers();
    }
}
