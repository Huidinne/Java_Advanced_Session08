package Ex_04.subject;

import Ex_04.observer.Observer;

public interface Subject {

    void attach(Observer o);

    void detach(Observer o);

    void notifyObservers();

}
