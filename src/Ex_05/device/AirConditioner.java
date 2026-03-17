package Ex_05.device;

import Ex_05.observer.Observer;

public class AirConditioner implements Observer {

    private int temperature = 25;

    public void setTemperature(int temp) {
        temperature = temp;
        System.out.println("Điều hòa: Nhiệt độ = " + temp);
    }

    @Override
    public void update(int roomTemp) {

        if (roomTemp > 30) {
            System.out.println("Điều hòa: Nhiệt độ = " + temperature);
        }
    }

    public void showStatus() {
        System.out.println("Điều hòa đang set: " + temperature);
    }
}
