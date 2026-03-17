package Ex_01.device;

public class Fan implements Device {

    @Override
    public void turnOn() {
        System.out.println("Quạt: Đã bật.");
    }

    @Override
    public void turnOff() {
        System.out.println("Quạt: Đã tắt.");
    }
}
