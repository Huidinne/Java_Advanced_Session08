package Ex_05.device;

import Ex_05.observer.Observer;

public class Fan implements Observer {

    private String speed = "OFF";

    public void lowSpeed() {
        speed = "LOW";
        System.out.println("Quạt: Chạy tốc độ thấp");
    }

    public void highSpeed() {
        speed = "HIGH";
        System.out.println("Quạt: Chạy tốc độ mạnh");
    }

    @Override
    public void update(int temperature) {

        if (temperature > 30) {
            highSpeed();
        }
    }

    public void showStatus() {
        System.out.println("Quạt hiện tại: " + speed);
    }
}
