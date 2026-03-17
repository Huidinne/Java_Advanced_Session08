package Ex_04.device;

import Ex_04.observer.Observer;

public class Humidifier implements Observer {

    @Override
    public void update(int temperature) {

        System.out.println("Máy tạo ẩm: Điều chỉnh độ ẩm cho nhiệt độ " + temperature);

    }
}
